package com.education.student.controller;

import com.education.student.entity.StudentInfo;
import com.education.student.service.StudentInfoService;
import com.education.vo.ResponseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/info")
public class StudentInfoController {
    
    @Autowired
    private StudentInfoService studentInfoService;
    
    /**
     * 根据student_id获取学生信息
     */
    @GetMapping("/{studentId}")
    public ResponseVO getById(@PathVariable Long studentId) {
        StudentInfo studentInfo = studentInfoService.getByStudentId(studentId);
        if (studentInfo == null) {
            return ResponseVO.fail(404, "学生信息不存在");
        }
        return ResponseVO.success(studentInfo);
    }
    
    /**
     * 根据student_id更新学生信息（不更新id和student_id字段）
     */
    @PostMapping("/update")
    public ResponseVO update(@RequestBody StudentInfo studentInfo) {
        // 检查学生是否存在
        StudentInfo existingStudent = studentInfoService.getByStudentId(studentInfo.getStudentId());
        if (existingStudent == null) {
            return ResponseVO.fail(404, "学生信息不存在");
        }
        
        boolean result = studentInfoService.updateByStudentId(studentInfo);
        if (result) {
            return ResponseVO.success("更新成功");
        } else {
            return ResponseVO.fail(500, "更新失败");
        }
    }
}