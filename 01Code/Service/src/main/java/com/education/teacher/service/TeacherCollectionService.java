package com.education.teacher.service;

import com.education.teacher.vo.Result;
import java.util.List;

public interface TeacherCollectionService {
    Result<List<Object>> getCollectionList(Long teacherId, String type);
    Result<Void> createFolder(String folderName); // 创建收藏夹
}