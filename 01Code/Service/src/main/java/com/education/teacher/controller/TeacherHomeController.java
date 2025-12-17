package com.education.teacher.controller;

import com.education.teacher.service.TeacherHomeService;
import com.education.teacher.vo.Result;
import com.education.teacher.vo.TeacherHomeVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 教师个人主页Controller
 */
@RestController
@RequestMapping("/teacher/home")
@RequiredArgsConstructor
@Tag(name = "教师个人主页", description = "教师个人主页信息接口")
public class TeacherHomeController {

    private final TeacherHomeService teacherHomeService;
    /**
     * 获取教师个人主页信息（我的视角/访客视角通用）
     */
    @GetMapping("/info")
    @Operation(summary = "获取个人主页信息", description = "获取教师个人主页的基础信息+数据概览")
    public Result<TeacherHomeVO> getHomeInfo(
            @Parameter(description = "教师ID", required = true) @RequestParam Long teacherId,
            @Parameter(description = "视角（my=我的视角，visitor=访客视角）", required = true) @RequestParam String viewMode) {

        try {
            TeacherHomeVO homeInfo = teacherHomeService.getTeacherHomeInfo(teacherId);


            // 访客视角：隐藏隐私字段
            if ("visitor".equals(viewMode)) {
                if (homeInfo.getTeacherInfo() != null) {
                    homeInfo.getTeacherInfo().setPhone(null);
                    homeInfo.getTeacherInfo().setWechat(null);
                    // 补充：若粉丝/关注列表不公开，也隐藏对应计数（可选）
                    if (homeInfo.getTeacherInfo().getIsFansPublic() == 0) {
                        homeInfo.getDataOverview().setFansCount(null);
                    }
                    if (homeInfo.getTeacherInfo().getIsFollowPublic() == 0) {
                        homeInfo.getDataOverview().setFollowCount(null);
                    }
                }
            }
            return Result.success(homeInfo);
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());
        }
    }
}