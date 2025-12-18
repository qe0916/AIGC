package com.education.controller.workflow;

import com.education.service.workflow.WorkflowLikeService;
import com.education.utils.ThreadLocalUtil;
import com.education.vo.ResponseVO;
import com.education.vo.workflow.LikeRequestVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/workflow/like")
@Tag(name = "作品点赞管理", description = "作品点赞接口")
public class WorkflowLikeController {

    @Autowired
    private WorkflowLikeService workflowLikeService;

    @PostMapping("/toggle")
    @Operation(summary = "点赞/取消点赞", description = "对作品进行点赞或取消点赞")
    public ResponseVO<Map<String, Object>> toggleLike(@RequestBody LikeRequestVO likeRequest) {
        try {
            // 获取当前用户ID
            Map<String, Object> userInfo = ThreadLocalUtil.get();
            if (userInfo == null || !userInfo.containsKey("userId")) {
                return ResponseVO.fail(401, "请先登录");
            }

            String userId = (String) userInfo.get("userId");
            likeRequest.setUserId(userId);

            boolean isLiked = workflowLikeService.toggleLike(likeRequest);
            Integer likeCount = workflowLikeService.getLikeCount(likeRequest.getTargetId());

            Map<String, Object> result = new HashMap<>();
            result.put("isLiked", isLiked);
            result.put("likeCount", likeCount);

            return ResponseVO.success(result);
        } catch (Exception e) {
            log.error("点赞操作失败", e);
            return ResponseVO.fail(500, "点赞操作失败");
        }
    }

    @GetMapping("/check/{workId}")
    @Operation(summary = "检查是否已点赞", description = "检查用户是否已点赞某个作品")
    public ResponseVO<Map<String, Boolean>> checkUserLike(@PathVariable Long workId) {
        try {
            // 获取当前用户ID
            Map<String, Object> userInfo = ThreadLocalUtil.get();
            if (userInfo == null || !userInfo.containsKey("userId")) {
                Map<String, Boolean> result = new HashMap<>();
                result.put("isLiked", false);
                return ResponseVO.success(result);
            }

            String userId = (String) userInfo.get("userId");
            boolean isLiked = workflowLikeService.checkUserLike(userId, workId);

            Map<String, Boolean> result = new HashMap<>();
            result.put("isLiked", isLiked);

            return ResponseVO.success(result);
        } catch (Exception e) {
            log.error("检查点赞状态失败", e);
            return ResponseVO.fail(500, "检查点赞状态失败");
        }
    }

    @GetMapping("/count/{workId}")
    @Operation(summary = "获取点赞数", description = "获取作品的点赞数量")
    public ResponseVO<Map<String, Integer>> getLikeCount(@PathVariable Long workId) {
        try {
            Integer count = workflowLikeService.getLikeCount(workId);

            Map<String, Integer> result = new HashMap<>();
            result.put("likeCount", count);

            return ResponseVO.success(result);
        } catch (Exception e) {
            log.error("获取点赞数失败", e);
            return ResponseVO.fail(500, "获取点赞数失败");
        }
    }
}