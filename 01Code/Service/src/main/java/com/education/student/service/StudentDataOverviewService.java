package com.education.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.education.student.entity.StudentDataOverview;

public interface StudentDataOverviewService extends IService<StudentDataOverview> {
    
    /**
     * 根据student_id获取学生数据概览
     * @param studentId 学生ID
     * @return 学生数据概览信息
     */
    StudentDataOverview getByStudentId(Long studentId);
    
    /**
     * 根据student_id更新学生数据概览（不更新id和student_id字段）
     * @param studentDataOverview 学生数据概览信息
     * @return 是否更新成功
     */
    boolean updateByStudentId(StudentDataOverview studentDataOverview);
}