package com.education.service.workflow.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.education.entity.workflow.WorkflowComment;
import com.education.mapper.workflow.WorkflowCommentMapper;
import com.education.service.workflow.WorkflowCommentService;
import com.education.vo.workflow.WorkflowCommentVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class WorkflowCommentServiceImpl extends ServiceImpl<WorkflowCommentMapper, WorkflowComment> implements WorkflowCommentService {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    @Transactional
    public boolean addComment(WorkflowComment comment) {
        try {
            // 设置父评论ID（默认0为根评论）
            if (comment.getParentId() == null) {
                comment.setParentId(0L);
            }

            // 保存评论
            boolean saveSuccess = this.save(comment);

            return saveSuccess;
        } catch (Exception e) {
            log.error("添加评论失败", e);
            throw new RuntimeException("添加评论失败", e);
        }
    }

    @Override
    @Transactional
    public boolean replyComment(WorkflowComment comment) {
        try {
            // 确保有父评论ID
            if (comment.getParentId() == null || comment.getParentId() == 0) {
                throw new RuntimeException("回复评论必须指定父评论ID");
            }

            // 保存回复
            boolean saveSuccess = this.save(comment);

            return saveSuccess;
        } catch (Exception e) {
            log.error("回复评论失败", e);
            throw new RuntimeException("回复评论失败", e);
        }
    }

    @Override
    public List<WorkflowCommentVO> getCommentListByPostId(Long postId, String sortBy) {
        try {
            // 获取顶级评论
            List<WorkflowComment> topComments;
            if ("hot".equals(sortBy)) {
                topComments = this.list(new QueryWrapper<WorkflowComment>()
                        .eq("work_id", postId)
                        .eq("parent_comment_id", 0)
                        .orderByDesc("like_count", "create_time"));
            } else {
                topComments = this.list(new QueryWrapper<WorkflowComment>()
                        .eq("work_id", postId)
                        .eq("parent_comment_id", 0)
                        .orderByDesc("create_time"));
            }

            // 转换为VO
            List<WorkflowCommentVO> commentVOS = new ArrayList<>();
            for (WorkflowComment comment : topComments) {
                commentVOS.add(convertToCommentVO(comment));
            }

            return commentVOS;
        } catch (Exception e) {
            log.error("获取评论列表失败", e);
            throw new RuntimeException("获取评论列表失败", e);
        }
    }

    @Override
    @Transactional
    public boolean deleteComment(Long commentId, String userId) {
        try {
            WorkflowComment comment = this.getById(commentId);
            if (comment == null) {
                return false;
            }

            // 检查是否是自己的评论（数据库中是user_name字段）
            if (!comment.getUserId().equals(userId)) {
                return false;
            }

            // 删除评论
            return this.removeById(commentId);
        } catch (Exception e) {
            log.error("删除评论失败", e);
            throw new RuntimeException("删除评论失败", e);
        }
    }

    /**
     * 将WorkflowComment转换为WorkflowCommentVO
     */
    private WorkflowCommentVO convertToCommentVO(WorkflowComment comment) {
        WorkflowCommentVO commentVO = new WorkflowCommentVO();
        BeanUtils.copyProperties(comment, commentVO);

        // 处理时间字段
        if (comment.getCreateTime() != null) {
            try {
                commentVO.setCreateTime(LocalDateTime.parse(comment.getCreateTime(), formatter));
            } catch (Exception e) {
                log.warn("时间格式解析失败: {}", comment.getCreateTime());
            }
        }

        // 设置用户信息
        commentVO.setUserId(comment.getUserId());
        commentVO.setUserName(comment.getUserId()); // 暂时用user_id作为用户名

        // 获取回复列表
        List<WorkflowComment> replies = this.list(new QueryWrapper<WorkflowComment>()
                .eq("parent_comment_id", comment.getId())
                .orderByAsc("create_time"));

        List<WorkflowCommentVO> replyVOs = new ArrayList<>();
        for (WorkflowComment reply : replies) {
            replyVOs.add(convertToReplyVO(reply));
        }
        commentVO.setReplies(replyVOs);
        commentVO.setReplyCount(replyVOs.size());

        return commentVO;
    }

    /**
     * 将回复转换为VO
     */
    private WorkflowCommentVO convertToReplyVO(WorkflowComment comment) {
        WorkflowCommentVO commentVO = new WorkflowCommentVO();
        BeanUtils.copyProperties(comment, commentVO);

        // 处理时间字段
        if (comment.getCreateTime() != null) {
            try {
                commentVO.setCreateTime(LocalDateTime.parse(comment.getCreateTime(), formatter));
            } catch (Exception e) {
                log.warn("时间格式解析失败: {}", comment.getCreateTime());
            }
        }

        // 设置用户信息
        commentVO.setUserId(comment.getUserId());
        commentVO.setUserName(comment.getUserId());

        // 设置父评论用户名
        if (comment.getParentId() != null && comment.getParentId() != 0) {
            WorkflowComment parentComment = this.getById(comment.getParentId());
            if (parentComment != null) {
                commentVO.setParentUserName(parentComment.getUserId());
            }
        }

        return commentVO;
    }
}