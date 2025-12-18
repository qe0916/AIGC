package com.education.teacher.service;

import com.education.teacher.vo.CourseVO;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import java.util.Map;

public interface TeacherAcademyService {
    Result<PageVO<CourseVO>> getMyCourses(Long teacherId);
    Result<Map<String, Object>> generateAiStudyPlan(Long courseId);
}