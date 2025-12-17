package com.education.teacher.service;

import com.education.teacher.vo.MessageVO;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;

import java.util.List;

public interface MessageService {
    Result<PageVO<MessageVO>> getMessages(Long teacherId, String type, int page, int size);

    Result<Void> markAsRead(Long teacherId, List<Long> msgIds);

    Result<Void> markAllRead(Long teacherId);

    Result<Void> deleteMessage(Long teacherId, Long msgId);
}