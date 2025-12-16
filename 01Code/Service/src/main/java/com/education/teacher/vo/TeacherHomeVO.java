package com.education.teacher.vo;

import com.education.teacher.entity.TeacherDataOverview;
import com.education.teacher.entity.TeacherInfo;
import lombok.Data;

/**
 * 教师个人主页VO（整合信息+数据概览）
 */
@Data
public class TeacherHomeVO {
    /** 教师基础信息 */
    private TeacherInfo teacherInfo;
    /** 教师数据概览 */
    private TeacherDataOverview dataOverview;
}