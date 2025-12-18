package com.education.service.workflow.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.education.entity.workflow.WorkflowLike;
import com.education.mapper.workflow.WorkflowLikeMapper;
import com.education.mapper.workflow.WorkflowPostMapper;
import com.education.service.workflow.WorkflowLikeService;
import com.education.vo.workflow.LikeRequestVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@Service
public class WorkflowLikeServiceImpl extends ServiceImpl<WorkflowLikeMapper, WorkflowLike> implements WorkflowLikeService {

    @Autowired
    private WorkflowPostMapper workflowPostMapper;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    @Transactional
    public boolean toggleLike(LikeRequestVO likeRequest) {
        try {
            // 检查是否已存在点赞记录
            WorkflowLike existingLike = baseMapper.getUserLikeWork(
                    likeRequest.getTargetId(),
                    likeRequest.getUserId()
            );

            boolean isLiked;

            if (existingLike != null) {
                // 如果已存在，切换状态
                existingLike.setStatus(likeRequest.getLike() ? 1 : 0);
                existingLike.setCreateTime(LocalDateTime.now().format(formatter));
                baseMapper.updateLikeStatus(existingLike.getId(), existingLike.getStatus());
                isLiked = true;
            } else if (likeRequest.getLike()) {
                // 如果不存在且要点赞，创建新记录
                WorkflowLike newLike = new WorkflowLike();
                newLike.setWorkId(likeRequest.getTargetId());
                newLike.setUserId(likeRequest.getUserId());
                newLike.setCreateTime(LocalDateTime.now().format(formatter));
                newLike.setStatus(1);
                isLiked = this.save(newLike);
            } else {
                // 如果要取消点赞且记录不存在，返回成功
                isLiked = true;
            }

            if (isLiked) {
                // 更新作品的点赞数
                updateWorkLikeCount(likeRequest.getTargetId());
            }

            return isLiked;
        } catch (Exception e) {
            log.error("切换点赞状态失败", e);
            throw new RuntimeException("切换点赞状态失败", e);
        }
    }

    @Override
    public boolean checkUserLike(String userId, Long workId) {
        try {
            Integer count = baseMapper.checkUserLikeWork(workId, userId);
            return count != null && count > 0;
        } catch (Exception e) {
            log.error("检查用户点赞状态失败", e);
            throw new RuntimeException("检查用户点赞状态失败", e);
        }
    }

    @Override
    public Integer getLikeCount(Long workId) {
        try {
            Integer count = baseMapper.getWorkLikeCount(workId);
            return count != null ? count : 0;
        } catch (Exception e) {
            log.error("获取点赞数失败", e);
            throw new RuntimeException("获取点赞数失败", e);
        }
    }

    /**
     * 更新作品的点赞数（更新comfyui_work_detail表）
     */
    private void updateWorkLikeCount(Long workId) {
        try {
            Integer likeCount = getLikeCount(workId);
            workflowPostMapper.updateLikeCount(workId, likeCount);
        } catch (Exception e) {
            log.error("更新作品点赞数失败", e);
            throw new RuntimeException("更新作品点赞数失败", e);
        }
    }
}