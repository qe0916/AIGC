package com.education.teacher.service;

import com.education.teacher.vo.CreationVO;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import java.util.Map;

public interface TeacherCreationService {
    Result<PageVO<CreationVO>> getCreationList(Long teacherId, String type, int page, int size);
    Result<Map<String, String>> parseRemixParams(Long creationId);
    Result<String> publishCreation(Long creationId);
}