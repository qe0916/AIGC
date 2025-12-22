package com.education.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.education.student.entity.StudentCollection;
import com.education.student.mapper.StudentCollectionMapper;
import com.education.student.service.StudentCollectionService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentCollectionServiceImpl extends ServiceImpl<StudentCollectionMapper, StudentCollection> implements StudentCollectionService {
    
    @Override
    public Page<StudentCollection> getCollectionListByStudentId(Long studentId, Integer pageNum, Integer pageSize) {
        // 构造查询条件：指定学生ID且未删除的收藏
        QueryWrapper<StudentCollection> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("student_id", studentId);
        queryWrapper.eq("is_deleted", 0); // 只查询未删除的收藏
        queryWrapper.orderByDesc("collect_time"); // 按收藏时间倒序排列
        
        // 分页查询
        Page<StudentCollection> page = new Page<>(pageNum, pageSize);
        return page(page, queryWrapper);
    }
    
    @Override
    public List<StudentCollection> getAllCollectionsByStudentId(Long studentId) {
        // 构造查询条件：指定学生ID且未删除的收藏
        QueryWrapper<StudentCollection> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("student_id", studentId);
        queryWrapper.eq("is_deleted", 0); // 只查询未删除的收藏
        queryWrapper.orderByDesc("collect_time"); // 按收藏时间倒序排列
        
        return list(queryWrapper);
    }
}