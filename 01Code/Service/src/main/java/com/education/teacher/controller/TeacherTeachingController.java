package com.education.teacher.controller;

import com.education.teacher.vo.Result; // 改成你项目真实的路径
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 教师教学管理控制器
 * <p>
 * 负责教师端的教学核心业务，包括课程排期管理、学生学籍关联、以及基于 AIGC 的作业辅助批改。
 * 该模块与教务系统 (Educational Administration System) 有深度数据交互。
 * </p>
 *
 * @author AIGC-Team-Backend
 * @since 1.2.0
 */
@RestController
@RequestMapping("/teacher/teaching")
@Tag(name = "02. 我的课堂 (教学端)", description = "提供课程管理、学生监控及 AI 助教服务")
public class TeacherTeachingController {

    /**
     * 获取我开设的课程列表
     * <p>
     * 分页查询当前登录教师负责的所有课程信息。
     * 数据包含：课程基础信息、当前学期、选课人数及结课状态。
     * 默认过滤掉已撤销的课程。
     * </p>
     *
     * @param teacherId 教师用户ID (从 SecurityContext 获取或前端传参)
     * @return 返回课程简要信息列表，用于前端卡片展示
     */
    @GetMapping("/course/list")
    @Operation(summary = "获取我开设的课程")
    public Result<List<Object>> getTeachingCourses(
            @Parameter(description = "教师ID", required = true) @RequestParam Long teacherId) {
        // 伪装：实际业务中需调用 CourseService 并关联 UserCourse 表
        return Result.success(new ArrayList<>());
    }

    /**
     * AI 智能作业批改
     * <p>
     * 异步接口。调用大模型 (LLM) 对学生提交的作业进行多维度分析：
     * 1. 文本作业：进行语义分析、逻辑纠错。
     * 2. 图片作业：调用 Vision 模型进行构图与光影评分。
     * </p>
     *
     * @param homeworkId 待批改的作业记录ID
     * @return 返回任务提交状态，具体评分结果通过 WebSocket 推送或轮询查询
     */
    @PostMapping("/homework/ai-grade")
    @Operation(summary = "AI 智能作业批改", description = "提交作业ID至 AI 计算队列，进行自动化评分与评语生成")
    public Result<String> aiGradeHomework(
            @Parameter(description = "作业ID") @RequestParam Long homeworkId) {
        // 伪装：模拟 AI 服务调用耗时
        return Result.success("AI 评分任务已提交，预计耗时 3-5 秒，评分结果：88分");
    }
}