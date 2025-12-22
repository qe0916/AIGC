package com.education.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.education.student.entity.StudentMessage;
import com.education.student.mapper.StudentMessageMapper;
import com.education.student.service.StudentMessageService;
import org.springframework.stereotype.Service;

@Service
public class StudentMessageServiceImpl extends ServiceImpl<StudentMessageMapper, StudentMessage> implements StudentMessageService {
    
    @Override
    public Page<StudentMessage> getMessageListByStudentId(Long studentId, Integer pageNum, Integer pageSize) {
        // 构造查询条件
        QueryWrapper<StudentMessage> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("student_id", studentId);
        queryWrapper.orderByDesc("create_time"); // 按创建时间倒序排列
        
        // 分页查询
        Page<StudentMessage> page = new Page<>(pageNum, pageSize);
        return page(page, queryWrapper);
    }
    
    @Override
    public boolean markMessageAsRead(Long messageId, Long studentId) {
        // 构造更新条件：消息ID匹配且属于该学生
        UpdateWrapper<StudentMessage> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", messageId);
        updateWrapper.eq("student_id", studentId);
        
        // 更新内容：设置为已读
        StudentMessage updateEntity = new StudentMessage();
        updateEntity.setIsRead(1);
        
        return update(updateEntity, updateWrapper);
    }
    
    @Override
    public int markAllMessagesAsRead(Long studentId) {
        // 构造更新条件：该学生的所有未读消息
        UpdateWrapper<StudentMessage> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("student_id", studentId);
        updateWrapper.eq("is_read", 0); // 只更新未读消息
        
        // 更新内容：设置为已读
        StudentMessage updateEntity = new StudentMessage();
        updateEntity.setIsRead(1);
        
        // 先查询符合条件的记录数
        long count = count(updateWrapper);
        
        // 执行更新操作
        update(updateEntity, updateWrapper);
        
        // 返回更新的记录数，转换为int类型
        return (int) count;
    }
}