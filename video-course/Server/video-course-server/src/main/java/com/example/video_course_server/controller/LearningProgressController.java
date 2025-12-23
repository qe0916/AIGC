package com.example.video_course_server.controller;

import com.example.video_course_server.dto.LearningProgressDTO;
import com.example.video_course_server.entity.LearningProgress;
import com.example.video_course_server.service.LearningProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/learning-progress")
@CrossOrigin(origins = "*") // 允许跨域访问，根据实际情况调整
public class LearningProgressController {

    @Autowired
    private LearningProgressService learningProgressService;

    /**
     * 获取用户学习进度概览（用于LearningProgress.vue组件）
     * GET /api/learning-progress/overview/{userId}
     *
     * @param userId 用户ID
     * @return 学习进度概览数据
     */
    @GetMapping("/overview/{userId}")
    public ResponseEntity<Map<String, Object>> getLearningProgressOverview(@PathVariable Long userId) {
        try {
            LearningProgressDTO progressDTO = learningProgressService.getUserLearningProgress(userId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", progressDTO);
            response.put("message", "获取学习进度成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "获取学习进度失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 获取用户所有学习记录
     * GET /api/learning-progress/all/{userId}
     *
     * @param userId 用户ID
     * @return 所有学习记录
     */
    @GetMapping("/all/{userId}")
    public ResponseEntity<Map<String, Object>> getAllLearningProgress(@PathVariable Long userId) {
        try {
            List<LearningProgress> progressList = learningProgressService.getAllUserProgress(userId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", progressList);
            response.put("count", progressList.size());
            response.put("message", "获取所有学习记录成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "获取学习记录失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 更新学习进度
     * PUT /api/learning-progress/update
     *
     * @param userId 用户ID
     * @param chapterId 章节ID
     * @param lastPlayedPosition 最后播放位置（秒）
     * @param status 学习状态（未学习/正在学习/已学习）
     * @return 更新结果
     */
    @PutMapping("/update")
    public ResponseEntity<Map<String, Object>> updateLearningProgress(
            @RequestParam Long userId,
            @RequestParam Long chapterId,
            @RequestParam(required = false) Integer lastPlayedPosition,
            @RequestParam(required = false) String status) {

        try {
            LearningProgress.Status statusEnum = null;
            if (status != null && !status.isEmpty()) {
                try {
                    statusEnum = LearningProgress.Status.valueOf(status);
                } catch (IllegalArgumentException e) {
                    statusEnum = LearningProgress.Status.未学习;
                }
            }

            LearningProgress updatedProgress = learningProgressService.updateLearningProgress(
                    userId, chapterId, lastPlayedPosition, statusEnum);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", updatedProgress);
            response.put("message", "更新学习进度成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "更新学习进度失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 获取特定章节的学习进度
     * GET /api/learning-progress/chapter
     *
     * @param userId 用户ID
     * @param chapterId 章节ID
     * @return 章节学习进度
     */
    @GetMapping("/chapter")
    public ResponseEntity<Map<String, Object>> getChapterProgress(
            @RequestParam Long userId,
            @RequestParam Long chapterId) {

        try {
            // 这里可以直接使用Repository查询
            // 在实际项目中，也可以在Service中封装此方法
            Map<String, Object> response = new HashMap<>();

            response.put("success", true);
            response.put("userId", userId);
            response.put("chapterId", chapterId);
            response.put("message", "获取章节进度成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "获取章节进度失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }
}