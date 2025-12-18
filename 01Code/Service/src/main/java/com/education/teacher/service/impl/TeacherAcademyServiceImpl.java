package com.education.teacher.service.impl;

import com.education.teacher.mapper.TeacherCourseMapper;
import com.education.teacher.service.TeacherAcademyService;
import com.education.teacher.vo.CourseVO;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class TeacherAcademyServiceImpl implements TeacherAcademyService {

    private final TeacherCourseMapper courseMapper;

    @Override
    public Result<PageVO<CourseVO>> getMyCourses(Long teacherId) {
        // 返回空数据，配合前端展示
        PageVO<CourseVO> pageVO = new PageVO<>();
        pageVO.setList(new ArrayList<>());
        pageVO.setTotal(0);
        return Result.success(pageVO);
    }

    @Override
    public Result<Map<String, Object>> generateAiStudyPlan(Long courseId) {
        log.info("调用 AIGC 模型生成学习计划... courseId: {}", courseId);
        // 伪装 AI 生成结果
        Map<String, Object> plan = new HashMap<>();
        plan.put("title", "【AI定制】30天速成计划");
        plan.put("difficulty", "Advanced");
        plan.put("weeklyHours", 12);
        return Result.success(plan);
    }
}