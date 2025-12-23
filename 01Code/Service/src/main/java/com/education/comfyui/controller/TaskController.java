package com.comfyui.controller;

import com.comfyui.dto.Result;
import com.comfyui.dto.TaskDTO;
import com.comfyui.entity.Task;
import com.comfyui.service.TaskService;
import com.comfyui.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    /**
     * 提交生成任务
     */
    @PostMapping("/submit")
    public Result<TaskDTO.SubmitResponse> submitTask(
            @RequestBody TaskDTO.SubmitRequest request,
            Authentication authentication) {
        try {
            Long userId = (Long) authentication.getPrincipal();

            // 检查积分
            if (!userService.hasEnoughCredits(userId, 1)) {
                return Result.error("积分不足，无法生成");
            }

            TaskDTO.SubmitResponse response = taskService.submitTask(userId, request.getPrompt());
            return Result.success("任务已提交", response);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取任务状态
     */
    @GetMapping("/{taskId}")
    public Result<TaskDTO.TaskInfo> getTaskStatus(
            @PathVariable String taskId,
            Authentication authentication) {
        try {
            Long userId = (Long) authentication.getPrincipal();
            TaskDTO.TaskInfo taskInfo = taskService.getTaskInfo(taskId, userId);
            return Result.success(taskInfo);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 取消任务
     */
    @PostMapping("/{taskId}/cancel")
    public Result<?> cancelTask(
            @PathVariable String taskId,
            Authentication authentication) {
        try {
            Long userId = (Long) authentication.getPrincipal();
            taskService.cancelTask(taskId, userId);
            return Result.success("任务已取消", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取用户任务历史
     */
    @GetMapping
    public Result<?> getUserTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            Authentication authentication) {
        try {
            Long userId = (Long) authentication.getPrincipal();
            Page<Task> tasks = taskService.getUserTasks(userId, page, size);

            List<Map<String, Object>> taskList = tasks.getContent().stream()
                    .map(t -> Map.<String, Object>of(
                            "taskId", t.getTaskId(),
                            "status", t.getStatus().name(),
                            "progress", t.getProgress() != null ? t.getProgress() : 0,
                            "resultUrl", t.getResultUrl() != null ? t.getResultUrl() : "",
                            "createdAt", t.getCreatedAt().toString()
                    ))
                    .collect(Collectors.toList());

            return Result.success(Map.of(
                    "tasks", taskList,
                    "pagination", Map.of(
                            "page", page,
                            "size", size,
                            "total", tasks.getTotalElements()
                    )
            ));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取队列统计
     */
    @GetMapping("/queue/stats")
    public Result<TaskDTO.QueueStats> getQueueStats() {
        TaskDTO.QueueStats stats = taskService.getQueueStats();
        return Result.success(stats);
    }
}
