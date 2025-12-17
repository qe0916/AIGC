package com.education.teacher.service;

import com.education.teacher.dto.TeacherEditDTO;
import com.education.teacher.vo.TeacherHomeVO;

/**
 * 教师个人主页Service
 */
public interface TeacherHomeService {
    /**
     * 获取教师个人主页信息
     */
    TeacherHomeVO getTeacherHomeInfo(Long teacherId);

    /**
     * 更新教师资料
     */
    void updateTeacherInfo(TeacherEditDTO editDTO);
}