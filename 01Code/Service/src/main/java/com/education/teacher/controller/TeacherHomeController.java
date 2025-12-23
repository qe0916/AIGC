package com.education.teacher.controller;

import com.education.teacher.service.TeacherHomeService;
import com.education.teacher.vo.Result;
import com.education.teacher.vo.TeacherHomeVO;
import com.education.teacher.dto.TeacherEditDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 教师个人主页Controller（完善更新功能）
 */
@RestController
@Slf4j
@RequestMapping("/teacher/home")
@RequiredArgsConstructor
@Tag(name = "教师个人主页", description = "教师个人主页信息接口")
public class TeacherHomeController {

    private final TeacherHomeService teacherHomeService;

    // ========== 获取个人信息 ==========
    @GetMapping("/info")
    @Operation(summary = "获取个人主页信息", description = "获取教师个人主页的基础信息+数据概览")
    public Result<TeacherHomeVO> getHomeInfo(
            @Parameter(description = "教师ID", required = true) @RequestParam Long teacherId,
            @Parameter(description = "视角（my=我的视角，visitor=访客视角）", required = true) @RequestParam String viewMode) {
        try {
            TeacherHomeVO homeInfo = teacherHomeService.getTeacherHomeInfo(teacherId);
            // 访客视角隐藏隐私
            if ("visitor".equals(viewMode) && homeInfo.getTeacherInfo() != null) {
                homeInfo.getTeacherInfo().setPhone(null);
                homeInfo.getTeacherInfo().setWechat(null);
                if (homeInfo.getTeacherInfo().getIsFansPublic() == 0) {
                    homeInfo.getDataOverview().setFansCount(null);
                }
                if (homeInfo.getTeacherInfo().getIsFollowPublic() == 0) {
                    homeInfo.getDataOverview().setFollowCount(null);
                }
            }
//            log.info("获取教师信息：" + Result.success(homeInfo));
            return Result.success(homeInfo);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.fail("获取信息失败：" + e.getMessage());
        }
    }

    // ========== 更新个人信息 ==========
    @PostMapping("/updateInfo")
    @Operation(summary = "更新教师资料", description = "编辑教师个人信息（不含头像）")
    public Result<Void> updateHomeInfo(@Validated @RequestBody TeacherEditDTO editDTO) { // 增加@Validated校验
        try {
            teacherHomeService.updateTeacherInfo(editDTO);
            return Result.success();
        } catch (Exception e) {
            e.printStackTrace();
            return Result.fail("更新失败：" + e.getMessage());
        }
    }
}