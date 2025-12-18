package com.education.service.workflow.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.education.entity.workflow.WorkflowFeedback;
import com.education.mapper.workflow.WorkflowFeedbackMapper;
import com.education.service.workflow.WorkflowFeedbackService;
import com.education.vo.workflow.WorkflowFeedbackVO;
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
public class WorkflowFeedbackServiceImpl extends ServiceImpl<WorkflowFeedbackMapper, WorkflowFeedback> implements WorkflowFeedbackService {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    @Transactional
    public boolean addFeedback(WorkflowFeedback feedback) {
        try {
            // 保存返图
            boolean saveSuccess = this.save(feedback);

            return saveSuccess;
        } catch (Exception e) {
            log.error("添加返图失败", e);
            throw new RuntimeException("添加返图失败", e);
        }
    }

    @Override
    public List<WorkflowFeedbackVO> getFeedbackListByPostId(Long postId, String sortBy) {
        try {
            QueryWrapper<WorkflowFeedback> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("work_id", postId);

            // 排序
            if ("hot".equals(sortBy)) {
                queryWrapper.orderByDesc("like_count", "publish_time");
            } else {
                queryWrapper.orderByDesc("publish_time");
            }

            List<WorkflowFeedback> feedbacks = this.list(queryWrapper);

            // 转换为VO
            List<WorkflowFeedbackVO> feedbackVOS = new ArrayList<>();
            for (WorkflowFeedback feedback : feedbacks) {
                feedbackVOS.add(convertToFeedbackVO(feedback));
            }

            return feedbackVOS;
        } catch (Exception e) {
            log.error("获取返图列表失败", e);
            throw new RuntimeException("获取返图列表失败", e);
        }
    }

    @Override
    @Transactional
    public boolean deleteFeedback(Long feedbackId, String userId) {
        try {
            WorkflowFeedback feedback = this.getById(feedbackId);
            if (feedback == null) {
                return false;
            }

            // 检查是否是自己的返图
            if (!feedback.getUserId().equals(userId)) {
                return false;
            }

            // 删除返图
            return this.removeById(feedbackId);
        } catch (Exception e) {
            log.error("删除返图失败", e);
            throw new RuntimeException("删除返图失败", e);
        }
    }

    /**
     * 将WorkflowFeedback转换为WorkflowFeedbackVO
     */
    private WorkflowFeedbackVO convertToFeedbackVO(WorkflowFeedback feedback) {
        WorkflowFeedbackVO feedbackVO = new WorkflowFeedbackVO();
        BeanUtils.copyProperties(feedback, feedbackVO);

        // 处理时间字段
        if (feedback.getCreateTime() != null) {
            try {
                feedbackVO.setCreateTime(LocalDateTime.parse(feedback.getCreateTime(), formatter));
            } catch (Exception e) {
                log.warn("时间格式解析失败: {}", feedback.getCreateTime());
            }
        }

        // 设置用户信息
        feedbackVO.setUserId(feedback.getUserId());
        feedbackVO.setUserName(feedback.getUserId()); // 暂时用publish_user作为用户名

        return feedbackVO;
    }
}