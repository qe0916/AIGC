package com.education.controller.workflow;

import com.education.annotation.PassToken;
import com.education.service.workflow.WorkflowPostService;
import com.education.vo.ResponseVO;
import com.education.vo.workflow.WorkflowPostDetailVO;
import com.education.vo.workflow.WorkflowPostPreviewVO;
import com.education.vo.workflow.WorkflowPostQueryVO;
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
@RequestMapping("/api/workflow/post")
@Tag(name = "作品管理", description = "ComfyUI作品管理接口")
public class WorkflowPostController {

    @Autowired
    private WorkflowPostService workflowPostService;

    @PassToken
    @PostMapping("/list")
    @Operation(summary = "获取作品列表", description = "根据条件获取作品列表，支持分页、排序、筛选")
    public ResponseVO<List<WorkflowPostPreviewVO>> getPostList(@RequestBody WorkflowPostQueryVO queryVO) {
        try {
            List<WorkflowPostPreviewVO> postList = workflowPostService.getPostPreviewList(queryVO);
            return ResponseVO.success(postList);
        } catch (Exception e) {
            log.error("获取作品列表失败", e);
            return ResponseVO.fail(500, "获取作品列表失败");
        }
    }

    @PassToken
    @GetMapping("/detail/{postId}")
    @Operation(summary = "获取作品详情", description = "根据作品ID获取作品详情")
    public ResponseVO<WorkflowPostDetailVO> getPostDetail(@PathVariable String postId) {
        try {
            // 增加下载量（对应数据库的download_count）
            workflowPostService.increaseViewCount(postId);

            WorkflowPostDetailVO detail = workflowPostService.getPostDetail(postId);
            if (detail == null) {
                return ResponseVO.fail(404, "作品不存在或已被隐藏");
            }

            return ResponseVO.success(detail);
        } catch (Exception e) {
            log.error("获取作品详情失败", e);
            return ResponseVO.fail(500, "获取作品详情失败");
        }
    }

    @PassToken
    @GetMapping("/tag/{tag}")
    @Operation(summary = "根据标签获取作品", description = "根据标签获取作品列表")
    public ResponseVO<List<WorkflowPostPreviewVO>> getPostsByTag(
            @PathVariable String tag,
            @RequestParam(defaultValue = "latest") String sortBy) {
        try {
            List<WorkflowPostPreviewVO> posts = workflowPostService.getPostsByTag(tag, sortBy);
            return ResponseVO.success(posts);
        } catch (Exception e) {
            log.error("根据标签获取作品失败", e);
            return ResponseVO.fail(500, "根据标签获取作品失败");
        }
    }

    @PassToken
    @GetMapping("/author/{authorId}")
    @Operation(summary = "根据作者获取作品", description = "根据作者ID获取作品列表")
    public ResponseVO<List<WorkflowPostPreviewVO>> getPostsByAuthor(
            @PathVariable String authorId,
            @RequestParam(defaultValue = "latest") String sortBy) {
        try {
            List<WorkflowPostPreviewVO> posts = workflowPostService.getPostsByAuthor(authorId, sortBy);
            return ResponseVO.success(posts);
        } catch (Exception e) {
            log.error("根据作者获取作品失败", e);
            return ResponseVO.fail(500, "根据作者获取作品失败");
        }
    }

    @PassToken
    @GetMapping("/latest")
    @Operation(summary = "获取最新作品", description = "获取最新发布的作品")
    public ResponseVO<List<WorkflowPostPreviewVO>> getLatestPosts(
            @RequestParam(defaultValue = "10") int limit) {
        try {
            List<WorkflowPostPreviewVO> posts = workflowPostService.getLatestPosts(limit);
            return ResponseVO.success(posts);
        } catch (Exception e) {
            log.error("获取最新作品失败", e);
            return ResponseVO.fail(500, "获取最新作品失败");
        }
    }

    @PassToken
    @GetMapping("/test")
    @Operation(summary = "测试接口", description = "测试接口是否正常")
    public ResponseVO<Map<String, String>> test() {
        Map<String, String> result = new HashMap<>();
        result.put("status", "success");
        result.put("message", "WorkflowPostController is working");
        return ResponseVO.success(result);
    }
}