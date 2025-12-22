package com.education.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.education.student.entity.StudentInfo;

public interface StudentInfoService extends IService<StudentInfo> {
    
    /**
     * 根据student_id获取学生信息
     * @param studentId 学生ID
     * @return 学生信息
     */
    StudentInfo getByStudentId(Long studentId);
    
    /**
     * 根据student_id更新学生信息（不更新id和student_id字段）
     * @param studentInfo 学生信息
     * @return 是否更新成功
     */
    boolean updateByStudentId(StudentInfo studentInfo);
}