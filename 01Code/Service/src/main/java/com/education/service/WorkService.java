package com.education.service;

import com.education.dto.CommentDTO;
import com.education.vo.CommentVO;
import com.education.vo.WorkVO;
import com.education.common.PageResult;

public interface WorkService {

    WorkVO getWorkDetail(Long id);

    Boolean likeWork(Long workId);

    // 添加这个方法
    Boolean collectWork(Long workId);

    Boolean commentWork(Long workId, CommentDTO commentDTO);

    PageResult<CommentVO> getWorkComments(Long workId, Integer page, Integer size);
}