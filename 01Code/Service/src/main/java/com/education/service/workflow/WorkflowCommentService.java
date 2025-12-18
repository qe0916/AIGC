package com.education.service.workflow;

import com.baomidou.mybatisplus.extension.service.IService;
import com.education.entity.workflow.WorkflowComment;
import com.education.vo.workflow.WorkflowCommentVO;

import java.util.List;

public interface WorkflowCommentService extends IService<WorkflowComment> {

    /**
     * 添加评论
     */
    boolean addComment(WorkflowComment comment);

    /**
     * 回复评论
     */
    boolean replyComment(WorkflowComment comment);

    /**
     * 获取作品的评论列表
     */
    List<WorkflowCommentVO> getCommentListByPostId(Long postId, String sortBy);

    /**
     * 删除评论
     */
    boolean deleteComment(Long commentId, String userId);
}