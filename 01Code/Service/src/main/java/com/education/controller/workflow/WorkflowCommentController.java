package com.education.controller.workflow;

import com.education.entity.workflow.WorkflowComment;
import com.education.service.workflow.WorkflowCommentService;
import com.education.utils.ThreadLocalUtil;
import com.education.vo.ResponseVO;
import com.education.vo.workflow.WorkflowCommentVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/workflow/comment")
@Tag(name = "作品评论管理", description = "作品评论、回复等接口")
public class WorkflowCommentController {

    @Autowired
    private WorkflowCommentService workflowCommentService;

    @PostMapping("/add")
    @Operation(summary = "添加评论", description = "给作品添加评论")
    public ResponseVO<String> addComment(@RequestBody WorkflowComment comment) {
        try {
            // 获取当前用户ID
            Map<String, Object> userInfo = ThreadLocalUtil.get();
            if (userInfo == null || !userInfo.containsKey("userId")) {
                return ResponseVO.fail(401, "请先登录");
            }

            String userId = (String) userInfo.get("userId");
            comment.setUserId(userId);

            boolean success = workflowCommentService.addComment(comment);
            if (success) {
                return ResponseVO.success("评论成功");
            } else {
                return ResponseVO.fail(500, "评论失败");
            }
        } catch (Exception e) {
            log.error("添加评论失败", e);
            return ResponseVO.fail(500, "添加评论失败");
        }
    }

    @PostMapping("/reply")
    @Operation(summary = "回复评论", description = "回复作品的评论")
    public ResponseVO<String> replyComment(@RequestBody WorkflowComment comment) {
        try {
            // 获取当前用户ID
            Map<String, Object> userInfo = ThreadLocalUtil.get();
            if (userInfo == null || !userInfo.containsKey("userId")) {
                return ResponseVO.fail(401, "请先登录");
            }

            String userId = (String) userInfo.get("userId");
            comment.setUserId(userId);

            boolean success = workflowCommentService.replyComment(comment);
            if (success) {
                return ResponseVO.success("回复成功");
            } else {
                return ResponseVO.fail(500, "回复失败");
            }
        } catch (Exception e) {
            log.error("回复评论失败", e);
            return ResponseVO.fail(500, "回复评论失败");
        }
    }

    @GetMapping("/list/{postId}")
    @Operation(summary = "获取评论列表", description = "获取作品的评论列表")
    public ResponseVO<List<WorkflowCommentVO>> getCommentList(
            @PathVariable Long postId,
            @RequestParam(defaultValue = "latest") String sortBy) {
        try {
            List<WorkflowCommentVO> comments = workflowCommentService.getCommentListByPostId(postId, sortBy);
            return ResponseVO.success(comments);
        } catch (Exception e) {
            log.error("获取评论列表失败", e);
            return ResponseVO.fail(500, "获取评论列表失败");
        }
    }

    @DeleteMapping("/delete/{commentId}")
    @Operation(summary = "删除评论", description = "删除评论（只能删除自己的评论）")
    public ResponseVO<String> deleteComment(@PathVariable Long commentId) {
        try {
            // 获取当前用户ID
            Map<String, Object> userInfo = ThreadLocalUtil.get();
            if (userInfo == null || !userInfo.containsKey("userId")) {
                return ResponseVO.fail(401, "请先登录");
            }

            String userId = (String) userInfo.get("userId");
            boolean success = workflowCommentService.deleteComment(commentId, userId);
            if (success) {
                return ResponseVO.success("删除成功");
            } else {
                return ResponseVO.fail(403, "删除失败，只能删除自己的评论");
            }
        } catch (Exception e) {
            log.error("删除评论失败", e);
            return ResponseVO.fail(500, "删除评论失败");
        }
    }
}