package com.education.student.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.education.student.entity.StudentCollection;
import java.util.List;

public interface StudentCollectionService extends IService<StudentCollection> {
    
    /**
     * 根据student_id获取收藏列表（支持分页）
     * @param studentId 学生ID
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 收藏列表分页数据
     */
    Page<StudentCollection> getCollectionListByStudentId(Long studentId, Integer pageNum, Integer pageSize);
    
    /**
     * 根据student_id获取所有收藏信息（不分页）
     * @param studentId 学生ID
     * @return 收藏列表
     */
    List<StudentCollection> getAllCollectionsByStudentId(Long studentId);
}