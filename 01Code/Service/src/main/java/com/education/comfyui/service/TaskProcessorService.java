package com.comfyui.service;

import com.comfyui.entity.Task;
import com.comfyui.websocket.WebSocketHandler;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 任务处理器 - 从Redis队列获取任务并执行
 */
@Slf4j
@Service
public class TaskProcessorService {

    private StringRedisTemplate redisTemplate;
    private final TaskService taskService;
    private final UserService userService;
    private final ComfyUIClientService comfyClient;
    private final WebSocketHandler wsHandler;
    private final Gson gson = new Gson();

    private static final String QUEUE_KEY = "comfyui:queue:pending";
    private volatile boolean isProcessing = false;
    private volatile boolean redisAvailable = false;

    @Autowired(required = false)
    public void setRedisTemplate(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.redisAvailable = (redisTemplate != null);
    }

    public TaskProcessorService(TaskService taskService, UserService userService, 
                               ComfyUIClientService comfyClient, WebSocketHandler wsHandler) {
        this.taskService = taskService;
        this.userService = userService;
        this.comfyClient = comfyClient;
        this.wsHandler = wsHandler;
    }

    /**
     * 定时检查队列并处理任务
     */
    @Scheduled(fixedDelay = 2000)
    public void processQueue() {
        if (isProcessing || !redisAvailable) {
            return;
        }

        try {
            // 从队列获取任务
            String taskDataStr = redisTemplate.opsForList().leftPop(QUEUE_KEY);
            if (taskDataStr == null) {
                return;
            }

            isProcessing = true;
            processTask(taskDataStr);
        } catch (Exception e) {
            log.error("处理队列任务出错", e);
        } finally {
            isProcessing = false;
        }
    }

    /**
     * 处理单个任务
     */
    @SuppressWarnings("unchecked")
    private void processTask(String taskDataStr) {
        Map<String, Object> taskData = gson.fromJson(taskDataStr, Map.class);
        String taskId = (String) taskData.get("taskId");
        Number userIdNum = (Number) taskData.get("userId");
        Long userId = userIdNum.longValue();
        Map<String, Object> prompt = (Map<String, Object>) taskData.get("prompt");
        String clientId = (String) taskData.get("clientId");

        log.info("开始处理任务: {}", taskId);

        try {
            // 更新状态为处理中
            taskService.updateTaskStatus(taskId, Task.TaskStatus.PROCESSING, 0, null, null);
            wsHandler.sendProgress(userId.toString(), taskId, 0, "开始处理");

            // 检查ComfyUI是否在线
            if (!comfyClient.isOnline()) {
                throw new RuntimeException("ComfyUI服务不可用");
            }

            // 提交到ComfyUI
            JsonObject result = comfyClient.queuePrompt(prompt, clientId);
            String promptId = result.get("prompt_id").getAsString();
            log.info("任务已提交到ComfyUI, promptId: {}", promptId);

            // 轮询等待完成（简化处理，生产环境建议用WebSocket）
            int maxWait = 300; // 最多等待300秒
            int progress = 0;
            for (int i = 0; i < maxWait; i++) {
                Thread.sleep(1000);
                
                JsonObject history = comfyClient.getHistory(promptId);
                if (history != null && history.has(promptId)) {
                    JsonObject promptHistory = history.getAsJsonObject(promptId);
                    
                    // 检查是否有输出
                    if (promptHistory.has("outputs") && !promptHistory.get("outputs").isJsonNull()) {
                        // 任务完成
                        log.info("任务完成: {}", taskId);
                        
                        // 获取输出图片URL（简化处理）
                        String resultUrl = "/api/uploads/" + taskId + ".png";
                        
                        // 扣除积分
                        userService.deductCredits(userId, 1);
                        
                        // 更新任务状态
                        taskService.updateTaskStatus(taskId, Task.TaskStatus.COMPLETED, 100, resultUrl, null);
                        wsHandler.sendCompleted(userId.toString(), taskId, resultUrl);
                        return;
                    }
                }
                
                // 模拟进度更新
                if (i % 5 == 0) {
                    progress = Math.min(90, (i * 100) / maxWait);
                    taskService.updateTaskStatus(taskId, Task.TaskStatus.PROCESSING, progress, null, null);
                    wsHandler.sendProgress(userId.toString(), taskId, progress, "生成中...");
                }
            }

            // 超时
            throw new RuntimeException("任务超时");

        } catch (Exception e) {
            log.error("任务执行失败: {}", taskId, e);
            taskService.updateTaskStatus(taskId, Task.TaskStatus.FAILED, null, null, e.getMessage());
            wsHandler.sendFailed(userId.toString(), taskId, e.getMessage());
        }
    }
}
