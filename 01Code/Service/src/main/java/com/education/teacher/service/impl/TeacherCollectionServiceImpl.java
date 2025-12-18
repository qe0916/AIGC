package com.education.teacher.service.impl;

import com.education.teacher.mapper.TeacherCollectionMapper;
import com.education.teacher.service.TeacherCollectionService;
import com.education.teacher.vo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherCollectionServiceImpl implements TeacherCollectionService {

    private final TeacherCollectionMapper collectionMapper;

    @Override
    public Result<List<Object>> getCollectionList(Long teacherId, String type) {
        // 返回空列表，前端Mock
        return Result.success(new ArrayList<>());
    }

    @Override
    public Result<Void> createFolder(String folderName) {
        // 假装创建了文件夹
        return Result.success(null);
    }
}