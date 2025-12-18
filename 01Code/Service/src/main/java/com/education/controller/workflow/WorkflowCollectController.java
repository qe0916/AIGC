package com.education.controller.workflow;

import com.education.service.workflow.WorkflowCollectService;
import com.education.utils.ThreadLocalUtil;
import com.education.vo.ResponseVO;
import com.education.vo.workflow.CollectRequestVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/workflow/collect")
@Tag(name = "作品收藏管理", description = "作品收藏接口")
public class WorkflowCollectController {

    @Autowired
    private WorkflowCollectService workflowCollectService;

    @PostMapping("/toggle")
    @Operation(summary = "收藏/取消收藏", description = "收藏或取消收藏作品")
    public ResponseVO<Map<String, Object>> toggleCollect(@RequestBody CollectRequestVO collectRequest) {
        try {
            // 获取当前用户ID
            Map<String, Object> userInfo = ThreadLocalUtil.get();
            if (userInfo == null || !userInfo.containsKey("userId")) {
                return ResponseVO.fail(401, "请先登录");
            }

            String userId = (String) userInfo.get("userId");
            collectRequest.setUserId(userId);

            boolean isCollected = workflowCollectService.toggleCollect(collectRequest);

            Map<String, Object> result = new HashMap<>();
            result.put("isCollected", isCollected);

            return ResponseVO.success(result);
        } catch (Exception e) {
            log.error("收藏操作失败", e);
            return ResponseVO.fail(500, "收藏操作失败");
        }
    }

    @GetMapping("/check/{workId}")
    @Operation(summary = "检查是否已收藏", description = "检查用户是否已收藏某个作品")
    public ResponseVO<Map<String, Boolean>> checkUserCollect(@PathVariable Long workId) {
        try {
            // 获取当前用户ID
            Map<String, Object> userInfo = ThreadLocalUtil.get();
            if (userInfo == null || !userInfo.containsKey("userId")) {
                Map<String, Boolean> result = new HashMap<>();
                result.put("isCollected", false);
                return ResponseVO.success(result);
            }

            String userId = (String) userInfo.get("userId");
            boolean isCollected = workflowCollectService.checkUserCollect(userId, workId);

            Map<String, Boolean> result = new HashMap<>();
            result.put("isCollected", isCollected);

            return ResponseVO.success(result);
        } catch (Exception e) {
            log.error("检查收藏状态失败", e);
            return ResponseVO.fail(500, "检查收藏状态失败");
        }
    }

    @GetMapping("/my")
    @Operation(summary = "获取我的收藏", description = "获取当前用户收藏的作品ID列表")
    public ResponseVO<List<Long>> getMyCollectWorks() {
        try {
            // 获取当前用户ID
            Map<String, Object> userInfo = ThreadLocalUtil.get();
            if (userInfo == null || !userInfo.containsKey("userId")) {
                return ResponseVO.fail(401, "请先登录");
            }

            String userId = (String) userInfo.get("userId");
            List<Long> workIds = workflowCollectService.getUserCollectWorkIds(userId);

            return ResponseVO.success(workIds);
        } catch (Exception e) {
            log.error("获取我的收藏失败", e);
            return ResponseVO.fail(500, "获取我的收藏失败");
        }
    }
}