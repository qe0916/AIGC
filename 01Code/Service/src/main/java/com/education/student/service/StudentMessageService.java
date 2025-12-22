package com.education.student.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.education.student.entity.StudentMessage;
import java.util.List;

public interface StudentMessageService extends IService<StudentMessage> {
    
    /**
     * 根据student_id获取消息列表（支持分页）
     * @param studentId 学生ID
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 消息列表分页数据
     */
    Page<StudentMessage> getMessageListByStudentId(Long studentId, Integer pageNum, Integer pageSize);
    
    /**
     * 标记特定消息为已读
     * @param messageId 消息ID
     * @param studentId 学生ID（用于验证权限）
     * @return 是否更新成功
     */
    boolean markMessageAsRead(Long messageId, Long studentId);
    
    /**
     * 标记学生所有消息为已读
     * @param studentId 学生ID
     * @return 更新的记录数
     */
    int markAllMessagesAsRead(Long studentId);
}