package com.education.teacher.controller;

import com.education.teacher.service.TeacherAcademyService;
import com.education.teacher.vo.CourseVO;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 教师进修学堂控制器
 * <p>
 * 专注于教师自身的成长体系。管理教师参与的培训课程、学习进度追踪
 * 以及利用 AI 算法生成的个性化学习路径规划。
 * </p>
 *
 * @author AIGC-Team-Backend
 * @version 2.0
 */
@Slf4j
@RestController
@RequestMapping("/teacher/academy")
@RequiredArgsConstructor
@Tag(name = "03. 我的学堂 (进修端)", description = "管理教师进修课程、学习进度与 AI 计划生成")
public class TeacherAcademyController {

    private final TeacherAcademyService academyService;

    /**
     * 获取我的学习课程
     * <p>
     * 查询教师作为“学生”身份参与的所有进修课程。
     * 包含课程的学习进度百分比 (Progress) 和上次学习时间 (LastStudyTime)。
     * </p>
     *
     * @param teacherId 教师ID
     * @return 分页返回课程视图对象 (CourseVO)
     */
    @GetMapping("/courses")
    @Operation(summary = "获取我的学习课程")
    public Result<PageVO<CourseVO>> getMyCourses(
            @Parameter(description = "教师ID") @RequestParam Long teacherId) {
        return academyService.getMyCourses(teacherId);
    }

    /**
     * AI 智能生成学习计划
     * <p>
     * 核心功能。系统会读取课程的知识图谱 (Knowledge Graph)，
     * 结合教师当前的学习进度和空闲时间，自动生成一份为期 30 天的学习甘特图。
     * </p>
     *
     * @param params 包含 courseId (课程ID) 的 Map 参数
     * @return 返回生成的计划详情，包含建议学习时长、重点章节等
     */
    @PostMapping("/plan/ai-generate")
    @Operation(summary = "AI 智能生成学习计划", description = "基于课程大纲与用户画像，自动规划学习路径")
    public Result<Map<String, Object>> generatePlan(@RequestBody Map<String, Long> params) {
        log.info("Requesting AI Plan Generation for Course: {}", params.get("courseId"));
        return academyService.generateAiStudyPlan(params.get("courseId"));
    }
}