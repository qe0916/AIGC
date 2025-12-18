package com.education.service.workflow;

import com.baomidou.mybatisplus.extension.service.IService;
import com.education.entity.workflow.WorkflowCollect;
import com.education.vo.workflow.CollectRequestVO;

import java.util.List;

public interface WorkflowCollectService extends IService<WorkflowCollect> {

    /**
     * 收藏/取消收藏作品
     */
    boolean toggleCollect(CollectRequestVO collectRequest);

    /**
     * 检查用户是否已收藏作品
     */
    boolean checkUserCollect(String userId, Long workId);  // 修改第二个参数为Long

    /**
     * 获取用户收藏的作品ID列表
     */
    List<Long> getUserCollectWorkIds(String userId);
}