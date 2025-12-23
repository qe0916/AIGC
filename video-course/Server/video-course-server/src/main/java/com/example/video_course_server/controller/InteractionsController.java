package com.example.video_course_server.controller;

import com.example.video_course_server.dto.*;
import com.example.video_course_server.entity.Interaction;
import com.example.video_course_server.service.InteractionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/interactions")
@CrossOrigin(origins = "*") // 允许跨域访问，根据实际情况调整
public class InteractionsController {

    @Autowired
    private InteractionService interactionService;

    /**
     * 获取课程的互动数据（教师任务 + 学生提问）
     * GET /api/interactions/course/{courseId}
     *
     * 对应TeachingInteraction.vue组件的数据需求
     *
     * @param courseId 课程ID
     * @return 互动数据
     */
    @GetMapping("/course/{courseId}")
    public ResponseEntity<Map<String, Object>> getCourseInteractions(@PathVariable Long courseId) {
        try {
            InteractionsResponseDTO responseDTO = interactionService.getCourseInteractions(courseId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", responseDTO);
            response.put("message", "获取互动数据成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "获取互动数据失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 学生提问
     * POST /api/interactions/question
     *
     * @param request 提问请求
     * @return 创建结果
     */
    @PostMapping("/question")
    public ResponseEntity<Map<String, Object>> askQuestion(@RequestBody QuestionRequest request) {
        try {
            Interaction question = new Interaction();
            question.setCourseId(request.getCourseId());
            question.setPublisherId(request.getPublisherId());
            question.setParentId(null); // 提问的parentId为null
            question.setContent(request.getContent());
            question.setTimestamp(LocalDateTime.now());

            Interaction savedQuestion = interactionService.addInteraction(question);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", savedQuestion);
            response.put("message", "提问成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "提问失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 回答问题
     * POST /api/interactions/answer
     *
     * @param request 回答请求
     * @return 创建结果
     */
    @PostMapping("/answer")
    public ResponseEntity<Map<String, Object>> answerQuestion(@RequestBody AnswerRequest request) {
        try {
            // 获取问题，以确定课程ID
            Interaction question = interactionService.getQuestionById(request.getQuestionId());
            if (question == null) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("success", false);
                errorResponse.put("message", "问题不存在");
                return ResponseEntity.badRequest().body(errorResponse);
            }

            Interaction answer = new Interaction();
            answer.setCourseId(question.getCourseId()); // 使用问题的课程ID
            answer.setPublisherId(request.getPublisherId());
            answer.setParentId(request.getQuestionId()); // 父级ID为问题ID
            answer.setContent(request.getContent());
            answer.setTimestamp(LocalDateTime.now());

            Interaction savedAnswer = interactionService.addInteraction(answer);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", savedAnswer);
            response.put("message", "回答成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "回答失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 获取问题的所有回答
     * GET /api/interactions/answers/{questionId}
     *
     * @param questionId 问题ID
     * @return 回答列表
     */
    @GetMapping("/answers/{questionId}")
    public ResponseEntity<Map<String, Object>> getQuestionAnswers(@PathVariable Long questionId) {
        try {
            java.util.List<AnswerDTO> answers = interactionService.getAnswersForQuestion(questionId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", answers);
            response.put("count", answers.size());
            response.put("message", "获取回答成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "获取回答失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 删除互动
     * DELETE /api/interactions/{interactionId}
     *
     * @param interactionId 互动ID
     * @return 删除结果
     */
    @DeleteMapping("/{interactionId}")
    public ResponseEntity<Map<String, Object>> deleteInteraction(@PathVariable Long interactionId) {
        try {
            interactionService.deleteInteraction(interactionId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "删除成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "删除失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 搜索互动
     * GET /api/interactions/search
     *
     * @param courseId 课程ID
     * @param keyword 关键词
     * @return 搜索结果
     */
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchInteractions(
            @RequestParam Long courseId,
            @RequestParam String keyword) {
        try {
            java.util.List<Interaction> results = interactionService.searchInteractions(courseId, keyword);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", results);
            response.put("count", results.size());
            response.put("message", "搜索成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "搜索失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    // 辅助方法：获取问题（在Service中应该有对应的方法）
    private Interaction getQuestionById(Long questionId) {
        // 这里应该调用Service的方法
        // 暂时返回null，实际项目中需要实现
        return null;
    }
}

// 请求体类
class QuestionRequest {
    private Long courseId;
    private Long publisherId;
    private String content;

    // getters and setters
    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public Long getPublisherId() { return publisherId; }
    public void setPublisherId(Long publisherId) { this.publisherId = publisherId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}

class AnswerRequest {
    private Long questionId;
    private Long publisherId;
    private String content;

    // getters and setters
    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }
    public Long getPublisherId() { return publisherId; }
    public void setPublisherId(Long publisherId) { this.publisherId = publisherId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}