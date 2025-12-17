package com.education.teacher.service.impl;

import com.education.teacher.entity.Message;
import com.education.teacher.mapper.MessageMapper;
import com.education.teacher.service.MessageService;
import com.education.teacher.vo.MessageVO;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final MessageMapper messageMapper;

    // 【必须与接口完全一致】返回值：Result<PageVO<MessageVO>>，参数类型也一致
    @Override
    public Result<PageVO<MessageVO>> getMessages(Long teacherId, String type, int page, int size) {
        int offset = (page - 1) * size;
        Integer isRead = null;
        if ("unread".equals(type)) {
            isRead = 0;
            type = null;
        }

        List<MessageVO> messageList = messageMapper.selectMessages(teacherId, type, isRead, offset, size);
        long total = messageMapper.countMessages(teacherId, type, isRead);

        PageVO<MessageVO> pageVO = new PageVO<>();
        pageVO.setList(messageList);
        pageVO.setTotal(total);

        return Result.success(pageVO);
    }

    // 其他方法保持不变
    @Override
    public Result<Void> markAsRead(Long teacherId, List<Long> msgIds) {
        messageMapper.updateReadStatus(msgIds, 1);
        return Result.success(null);
    }

    @Override
    public Result<Void> markAllRead(Long teacherId) {
        LambdaQueryWrapper<Message> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Message::getTeacherId, teacherId)
                .eq(Message::getIsRead, 0)
                .select(Message::getId);
        List<Message> messages = messageMapper.selectList(queryWrapper);
        List<Long> ids = messages.stream().map(Message::getId).collect(Collectors.toList());

        if (!ids.isEmpty()) {
            messageMapper.updateReadStatus(ids, 1);
        }
        return Result.success(null);
    }

    @Override
    public Result<Void> deleteMessage(Long teacherId, Long msgId) {
        int rows = messageMapper.deleteMessage(msgId, teacherId);
        if (rows > 0) {
            return Result.success(null);
        }
        return Result.fail("删除失败");
    }
}