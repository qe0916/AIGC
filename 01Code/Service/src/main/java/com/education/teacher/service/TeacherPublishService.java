package com.education.teacher.service;

import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import com.education.teacher.entity.TeacherPublishLog;

public interface TeacherPublishService {
    Result<PageVO<TeacherPublishLog>> getMyPublishList(Long teacherId, int page, int size);
    Result<String> revokePublish(Long publishId); // 撤销发布
}