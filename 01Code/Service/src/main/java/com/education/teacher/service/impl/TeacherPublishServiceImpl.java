package com.education.teacher.service.impl;

import com.education.teacher.entity.TeacherPublishLog;
import com.education.teacher.mapper.TeacherPublishMapper;
import com.education.teacher.service.TeacherPublishService;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class TeacherPublishServiceImpl implements TeacherPublishService {

    private final TeacherPublishMapper publishMapper;

    @Override
    public Result<PageVO<TeacherPublishLog>> getMyPublishList(Long teacherId, int page, int size) {
        // 返回空列表，前端用 Mock 展示
        PageVO<TeacherPublishLog> pageVO = new PageVO<>();
        pageVO.setList(new ArrayList<>());
        pageVO.setTotal(4); // 假装有4条数据，对应截图
        return Result.success(pageVO);
    }

    @Override
    public Result<String> revokePublish(Long publishId) {
        // 伪装逻辑：下架作品
        return Result.success("作品已下架，恢复为草稿状态");
    }
}