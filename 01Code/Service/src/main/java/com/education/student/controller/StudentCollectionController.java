package com.education.student.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.education.student.entity.StudentCollection;
import com.education.student.service.StudentCollectionService;
import com.education.vo.ResponseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student/collection")
public class StudentCollectionController {
    
    @Autowired
    private StudentCollectionService studentCollectionService;
    
    /**
     * 获取学生收藏列表（支持分页）
     * @param studentId 学生ID
     * @param pageNum 页码，默认为1
     * @param pageSize 每页数量，默认为10
     */
    @GetMapping("/list/{studentId}")
    public ResponseVO getCollectionList(
            @PathVariable Long studentId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        
        Page<StudentCollection> collectionPage = studentCollectionService.getCollectionListByStudentId(studentId, pageNum, pageSize);
        return ResponseVO.success(collectionPage);
    }
    
    /**
     * 获取学生所有收藏信息（不分页）
     * @param studentId 学生ID
     */
    @GetMapping("/all/{studentId}")
    public ResponseVO getAllCollections(@PathVariable Long studentId) {
        List<StudentCollection> collections = studentCollectionService.getAllCollectionsByStudentId(studentId);
        return ResponseVO.success(collections);
    }
}