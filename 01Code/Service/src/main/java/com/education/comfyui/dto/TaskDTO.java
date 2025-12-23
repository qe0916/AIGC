package com.comfyui.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

public class TaskDTO {

    @Data
    public static class SubmitRequest {
        private Map<String, Object> prompt;
    }

    @Data
    public static class SubmitResponse {
        private String taskId;
        private String clientId;
        private String status;
        private Integer queuePosition;
    }

    @Data
    public static class TaskInfo {
        private String taskId;
        private String status;
        private Integer progress;
        private String resultUrl;
        private String errorMessage;
        private Integer queuePosition;
        private LocalDateTime createdAt;
        private LocalDateTime completedAt;
    }

    @Data
    public static class QueueStats {
        private long pending;
        private long processing;
        private long completed;
        private long failed;
    }
}
