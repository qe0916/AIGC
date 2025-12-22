package com.education.student.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.education.student.entity.StudentMessage;
import com.education.student.service.StudentMessageService;
import com.education.vo.ResponseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/message")
public class StudentMessageController {
    
    @Autowired
    private StudentMessageService studentMessageService;
    
    /**
     * 获取学生消息列表（支持分页）
     * @param studentId 学生ID
     * @param pageNum 页码，默认为1
     * @param pageSize 每页数量，默认为10
     */
    @GetMapping("/list/{studentId}")
    public ResponseVO getMessageList(
            @PathVariable Long studentId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        
        Page<StudentMessage> messagePage = studentMessageService.getMessageListByStudentId(studentId, pageNum, pageSize);
        return ResponseVO.success(messagePage);
    }
    
    /**
     * 标记特定消息为已读
     * @param messageId 消息ID
     * @param studentId 学生ID
     */
    @PostMapping("/read/{messageId}")
    public ResponseVO markMessageAsRead(
            @PathVariable Long messageId,
            @RequestParam Long studentId) {
        
        boolean result = studentMessageService.markMessageAsRead(messageId, studentId);
        if (result) {
            return ResponseVO.success("消息已标记为已读");
        } else {
            return ResponseVO.fail(404, "消息不存在或无权限操作");
        }
    }
    
    /**
     * 标记学生所有消息为已读
     * @param studentId 学生ID
     */
    @PostMapping("/read-all")
    public ResponseVO markAllMessagesAsRead(@RequestParam Long studentId) {
        int count = studentMessageService.markAllMessagesAsRead(studentId);
        return ResponseVO.success("成功标记" + count + "条消息为已读");
    }
}