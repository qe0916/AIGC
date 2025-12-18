package com.education.controller.workflow;

import com.education.entity.workflow.WorkflowFeedback;
import com.education.service.workflow.WorkflowFeedbackService;
import com.education.utils.ThreadLocalUtil;
import com.education.vo.ResponseVO;
import com.education.vo.workflow.WorkflowFeedbackVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/workflow/feedback")
@Tag(name = "作品返图管理", description = "作品返图接口")
public class WorkflowFeedbackController {

    @Autowired
    private WorkflowFeedbackService workflowFeedbackService;

    @PostMapping("/add")
    @Operation(summary = "添加返图", description = "给作品添加返图")
    public ResponseVO<String> addFeedback(@RequestBody WorkflowFeedback feedback) {
        try {
            // 获取当前用户ID
            Map<String, Object> userInfo = ThreadLocalUtil.get();
            if (userInfo == null || !userInfo.containsKey("userId")) {
                return ResponseVO.fail(401, "请先登录");
            }

            String userId = (String) userInfo.get("userId");
            feedback.setUserId(userId);

            boolean success = workflowFeedbackService.addFeedback(feedback);
            if (success) {
                return ResponseVO.success("添加返图成功");
            } else {
                return ResponseVO.fail(500, "添加返图失败");
            }
        } catch (Exception e) {
            log.error("添加返图失败", e);
            return ResponseVO.fail(500, "添加返图失败");
        }
    }

    @GetMapping("/list/{postId}")
    @Operation(summary = "获取返图列表", description = "获取作品的返图列表")
    public ResponseVO<List<WorkflowFeedbackVO>> getFeedbackList(
            @PathVariable Long postId,
            @RequestParam(defaultValue = "latest") String sortBy) {
        try {
            List<WorkflowFeedbackVO> feedbacks = workflowFeedbackService.getFeedbackListByPostId(postId, sortBy);
            return ResponseVO.success(feedbacks);
        } catch (Exception e) {
            log.error("获取返图列表失败", e);
            return ResponseVO.fail(500, "获取返图列表失败");
        }
    }

    @DeleteMapping("/delete/{feedbackId}")
    @Operation(summary = "删除返图", description = "删除返图（只能删除自己的返图）")
    public ResponseVO<String> deleteFeedback(@PathVariable Long feedbackId) {
        try {
            // 获取当前用户ID
            Map<String, Object> userInfo = ThreadLocalUtil.get();
            if (userInfo == null || !userInfo.containsKey("userId")) {
                return ResponseVO.fail(401, "请先登录");
            }

            String userId = (String) userInfo.get("userId");
            boolean success = workflowFeedbackService.deleteFeedback(feedbackId, userId);
            if (success) {
                return ResponseVO.success("删除成功");
            } else {
                return ResponseVO.fail(403, "删除失败，只能删除自己的返图");
            }
        } catch (Exception e) {
            log.error("删除返图失败", e);
            return ResponseVO.fail(500, "删除返图失败");
        }
    }
}