package com.education.service.workflow;

import com.baomidou.mybatisplus.extension.service.IService;
import com.education.entity.workflow.WorkflowFeedback;
import com.education.vo.workflow.WorkflowFeedbackVO;

import java.util.List;

public interface WorkflowFeedbackService extends IService<WorkflowFeedback> {

    /**
     * 添加返图
     */
    boolean addFeedback(WorkflowFeedback feedback);

    /**
     * 获取作品的返图列表
     */
    List<WorkflowFeedbackVO> getFeedbackListByPostId(Long postId, String sortBy);

    /**
     * 删除返图
     */
    boolean deleteFeedback(Long feedbackId, String userId);
}