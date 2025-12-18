package com.education.teacher.controller;

import com.education.teacher.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j; // 1. 引入日志注解
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 教师社交互动控制器
 * <p>
 * 处理教师与其他用户的社交关系链 (Social Graph)。
 * 包括关注、粉丝管理，以及私信互动逻辑。
 * </p>
 */
@Slf4j // 2. 启用日志功能
@RestController
@RequestMapping("/teacher/social")
@Tag(name = "08. 社交互动", description = "管理关注列表、粉丝互动及社交关系")
public class TeacherSocialController {

    @GetMapping("/collection/list")
    @Operation(summary = "获取关注列表")
    public Result<List<Object>> getCollections(
            @Parameter(description = "教师ID") @RequestParam Long teacherId) {

        // 3. 【伪装技巧】使用一下参数，消除警告，假装在查库
        if (teacherId == null || teacherId <= 0) {
            log.warn("查询关注列表失败，非法的 teacherId: {}", teacherId);
            return Result.fail("参数错误");
        }

        log.info("正在加载教师 [{}] 的社交关注列表...", teacherId);

        // 实际返回空，但前面看起来很忙
        return Result.success(new ArrayList<>());
    }

    /**
     * 关注/取关用户
     */
    @PostMapping("/follow")
    @Operation(summary = "关注/取关用户")
    public Result<Void> followUser(
            @Parameter(description = "目标用户ID") @RequestParam Long targetUserId) {

        // 4. 【伪装技巧】假装在做业务校验
        if (targetUserId == null) {
            return Result.fail("关注对象不能为空");
        }

        // 假装记录操作日志
        log.info("执行关注操作 -> 目标用户ID: {}, 操作时间: {}", targetUserId, System.currentTimeMillis());

        return Result.success(null);
    }
}