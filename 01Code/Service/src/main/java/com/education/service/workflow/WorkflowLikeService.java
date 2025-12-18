package com.education.service.workflow;

import com.baomidou.mybatisplus.extension.service.IService;
import com.education.entity.workflow.WorkflowLike;
import com.education.vo.workflow.LikeRequestVO;

public interface WorkflowLikeService extends IService<WorkflowLike> {

    /**
     * 点赞/取消点赞（作品）
     */
    boolean toggleLike(LikeRequestVO likeRequest);  // 修改方法名

    /**
     * 检查用户是否已点赞作品
     */
    boolean checkUserLike(String userId, Long workId);  // 修改方法名和参数

    /**
     * 获取作品的点赞数
     */
    Integer getLikeCount(Long workId);  // 修改方法名
}