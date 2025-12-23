package com.education.service.impl;

import com.education.dto.CommentDTO;
import com.education.common.PageResult;
import com.education.vo.CommentVO;
import com.education.vo.WorkVO;
import com.education.service.WorkService;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class WorkServiceImpl implements WorkService {

    @Override
    public WorkVO getWorkDetail(Long id) {
        WorkVO workVO = new WorkVO();
        workVO.setId(id);
        workVO.setWorkName("测试作品");
        return workVO;
    }

    @Override
    public Boolean likeWork(Long workId) {
        // TODO: 实现点赞逻辑
        return true;
    }

    @Override
    public Boolean collectWork(Long workId) {
        // TODO: 实现收藏逻辑
        return true;
    }

    @Override
    public Boolean commentWork(Long workId, CommentDTO commentDTO) {
        // TODO: 实现评论逻辑
        return true;
    }

    @Override
    public PageResult<CommentVO> getWorkComments(Long workId, Integer page, Integer size) {
        List<CommentVO> comments = new ArrayList<>();
        CommentVO comment = new CommentVO();
        comment.setId(1L);
        comment.setContent("测试评论");
        comment.setUsername("测试用户");
        comments.add(comment);

        return new PageResult<>(comments, 1L, page, size);
    }
}