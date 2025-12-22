package com.education.student.controller;

import com.education.student.entity.StudentDataOverview;
import com.education.student.service.StudentDataOverviewService;
import com.education.vo.ResponseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/data/overview")
public class StudentDataOverviewController {
    
    @Autowired
    private StudentDataOverviewService studentDataOverviewService;
    
    /**
     * 根据student_id获取学生数据概览
     */
    @GetMapping("/{studentId}")
    public ResponseVO getById(@PathVariable Long studentId) {
        StudentDataOverview studentDataOverview = studentDataOverviewService.getByStudentId(studentId);
        if (studentDataOverview == null) {
            return ResponseVO.fail(404, "学生数据概览信息不存在");
        }
        return ResponseVO.success(studentDataOverview);
    }
    
    /**
     * 根据student_id更新学生数据概览（不更新id和student_id字段）
     */
    @PostMapping("/update")
    public ResponseVO update(@RequestBody StudentDataOverview studentDataOverview) {
        // 检查学生数据概览是否存在
        StudentDataOverview existingData = studentDataOverviewService.getByStudentId(studentDataOverview.getStudentId());
        if (existingData == null) {
            return ResponseVO.fail(404, "学生数据概览信息不存在");
        }
        
        boolean result = studentDataOverviewService.updateByStudentId(studentDataOverview);
        if (result) {
            return ResponseVO.success("更新成功");
        } else {
            return ResponseVO.fail(500, "更新失败");
        }
    }
}