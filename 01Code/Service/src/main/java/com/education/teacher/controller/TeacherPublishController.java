package com.education.teacher.controller;

import com.education.teacher.entity.TeacherPublishLog;
import com.education.teacher.service.TeacherPublishService;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 教师发布管理控制器
 * <p>
 * 专门管理已发布到公共广场 (Public Square) 的作品。
 * 提供发布记录查询、状态监控（审核通过/驳回）、以及作品的下架/撤回操作。
 * 只有审核通过的作品才会出现在此列表。
 * </p>
 */
@RestController
@RequestMapping("/teacher/publish")
@RequiredArgsConstructor
@Tag(name = "06. 我的发布管理", description = "管理已公开作品的生命周期与审核状态")
public class TeacherPublishController {

    private final TeacherPublishService publishService;

    /**
     * 获取我的发布列表
     * <p>
     * 查询所有处于 [已发布] 或 [审核中] 状态的作品。
     * 包含作品的实时互动数据（浏览量、点赞量）和审核反馈意见。
     * </p>
     *
     * @param teacherId 教师ID
     * @param page 页码
     * @param size 条数
     * @return 发布记录分页数据
     */
    @GetMapping("/list")
    @Operation(summary = "获取我的发布列表", description = "查看所有已公开作品的审核状态与互动数据")
    public Result<PageVO<TeacherPublishLog>> getList(
            @Parameter(description = "教师ID") @RequestParam Long teacherId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return publishService.getMyPublishList(teacherId, page, size);
    }

    /**
     * 下架/撤回发布
     * <p>
     * 将已发布的作品状态回滚为 [草稿] (Draft)。
     * 操作成功后，该作品将从公共广场移除，不再对其他用户可见。
     * </p>
     *
     * @param publishId 发布记录ID
     * @return 操作结果
     */
    @PostMapping("/revoke")
    @Operation(summary = "下架/撤回发布", description = "将已发布的作品撤回到草稿箱，同时从广场移除")
    public Result<String> revoke(
            @Parameter(description = "发布ID") @RequestParam Long publishId) {
        return publishService.revokePublish(publishId);
    }
}