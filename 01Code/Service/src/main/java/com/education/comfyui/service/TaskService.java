package com.comfyui.service;

import com.comfyui.dto.TaskDTO;
import com.comfyui.entity.Task;
import com.comfyui.repository.TaskRepository;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private StringRedisTemplate redisTemplate;
    private final ContentModerationService moderationService;
    private final Gson gson = new Gson();
    private volatile boolean redisAvailable = false;

    private static final String QUEUE_KEY = "comfyui:queue:pending";
    private static final String TASK_KEY_PREFIX = "comfyui:task:";

    @Autowired(required = false)
    public void setRedisTemplate(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.redisAvailable = (redisTemplate != null);
    }

    public TaskService(TaskRepository taskRepository, ContentModerationService moderationService) {
        this.taskRepository = taskRepository;
        this.moderationService = moderationService;
    }

    /**
     * 提交任务
     */
    @Transactional
    public TaskDTO.SubmitResponse submitTask(Long userId, Map<String, Object> prompt) {
        // 内容审核
        if (!moderationService.checkPrompt(prompt)) {
            throw new RuntimeException("内容审核未通过");
        }

        String taskId = UUID.randomUUID().toString();
        String clientId = UUID.randomUUID().toString();

        // 保存到数据库
        Task task = new Task();
        task.setTaskId(taskId);
        task.setUserId(userId);
        task.setPromptData(gson.toJson(prompt));
        task.setClientId(clientId);
        task.setStatus(Task.TaskStatus.PENDING);
        taskRepository.save(task);

        // 如果Redis可用，添加到Redis队列
        Integer queuePosition = 1;
        if (redisAvailable) {
            try {
                String taskData = gson.toJson(Map.of(
                        "taskId", taskId,
                        "userId", userId,
                        "prompt", prompt,
                        "clientId", clientId,
                        "createdAt", System.currentTimeMillis()
                ));
                redisTemplate.opsForList().rightPush(QUEUE_KEY, taskData);
                
                // 存储任务状态
                redisTemplate.opsForHash().put(TASK_KEY_PREFIX + taskId, "status", "PENDING");
                redisTemplate.expire(TASK_KEY_PREFIX + taskId, 7, TimeUnit.DAYS);

                // 获取队列位置
                Long position = redisTemplate.opsForList().size(QUEUE_KEY);
                queuePosition = position != null ? position.intValue() : 1;
            } catch (Exception e) {
                log.error("Redis操作失败，任务将直接存储在数据库", e);
            }
        } else {
            log.info("Redis不可用，任务将直接存储在数据库");
        }

        TaskDTO.SubmitResponse response = new TaskDTO.SubmitResponse();
        response.setTaskId(taskId);
        response.setClientId(clientId);
        response.setStatus("PENDING");
        response.setQueuePosition(queuePosition);
        return response;
    }

    /**
     * 获取任务状态
     */
    public TaskDTO.TaskInfo getTaskInfo(String taskId, Long userId) {
        Task task = taskRepository.findByTaskId(taskId)
                .orElseThrow(() -> new RuntimeException("任务不存在"));

        if (!task.getUserId().equals(userId)) {
            throw new RuntimeException("无权查看此任务");
        }

        TaskDTO.TaskInfo info = new TaskDTO.TaskInfo();
        info.setTaskId(task.getTaskId());
        info.setStatus(task.getStatus().name());
        info.setProgress(task.getProgress());
        info.setResultUrl(task.getResultUrl());
        info.setErrorMessage(task.getErrorMessage());
        info.setCreatedAt(task.getCreatedAt());
        info.setCompletedAt(task.getCompletedAt());

        // 如果是pending状态，计算队列位置
        if (task.getStatus() == Task.TaskStatus.PENDING) {
            info.setQueuePosition(getQueuePosition(taskId));
        }

        return info;
    }

    /**
     * 取消任务
     */
    @Transactional
    public void cancelTask(String taskId, Long userId) {
        Task task = taskRepository.findByTaskId(taskId)
                .orElseThrow(() -> new RuntimeException("任务不存在"));

        if (!task.getUserId().equals(userId)) {
            throw new RuntimeException("无权操作此任务");
        }

        if (task.getStatus() != Task.TaskStatus.PENDING) {
            throw new RuntimeException("只能取消排队中的任务");
        }

        task.setStatus(Task.TaskStatus.CANCELLED);
        taskRepository.save(task);

        // 从Redis队列中移除（简化处理）
        if (redisAvailable) {
            redisTemplate.opsForHash().put(TASK_KEY_PREFIX + taskId, "status", "CANCELLED");
        }
    }

    /**
     * 获取用户任务历史
     */
    public Page<Task> getUserTasks(Long userId, int page, int size) {
        return taskRepository.findByUserIdOrderByCreatedAtDesc(userId, PageRequest.of(page, size));
    }

    /**
     * 更新任务状态
     */
    @Transactional
    public void updateTaskStatus(String taskId, Task.TaskStatus status, Integer progress, String resultUrl, String errorMessage) {
        Task task = taskRepository.findByTaskId(taskId).orElse(null);
        if (task != null) {
            task.setStatus(status);
            if (progress != null) task.setProgress(progress);
            if (resultUrl != null) task.setResultUrl(resultUrl);
            if (errorMessage != null) task.setErrorMessage(errorMessage);
            if (status == Task.TaskStatus.COMPLETED || status == Task.TaskStatus.FAILED) {
                task.setCompletedAt(LocalDateTime.now());
            }
            taskRepository.save(task);
        }
    }

    /**
     * 获取队列统计
     */
    public TaskDTO.QueueStats getQueueStats() {
        TaskDTO.QueueStats stats = new TaskDTO.QueueStats();
        stats.setPending(taskRepository.countByStatus(Task.TaskStatus.PENDING));
        stats.setProcessing(taskRepository.countByStatus(Task.TaskStatus.PROCESSING));
        stats.setCompleted(taskRepository.countByStatus(Task.TaskStatus.COMPLETED));
        stats.setFailed(taskRepository.countByStatus(Task.TaskStatus.FAILED));
        return stats;
    }

    private Integer getQueuePosition(String taskId) {
        if (!redisAvailable) {
            // Redis不可用时，返回数据库中pending任务的数量
            return Math.toIntExact(taskRepository.countByStatus(Task.TaskStatus.PENDING));
        }
        
        Long size = redisTemplate.opsForList().size(QUEUE_KEY);
        if (size == null || size == 0) return 0;
        
        // 简化处理：返回队列长度作为位置
        return size.intValue();
    }
}
