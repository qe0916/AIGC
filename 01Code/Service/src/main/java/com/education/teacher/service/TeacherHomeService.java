package com.education.teacher.service;

import com.education.teacher.vo.TeacherHomeVO;

/**
 * 教师个人主页Service
 */
public interface TeacherHomeService {
    /**
     * 获取教师个人主页信息（整合基础信息+数据概览）
     */
    TeacherHomeVO getTeacherHomeInfo(Long teacherId);
}