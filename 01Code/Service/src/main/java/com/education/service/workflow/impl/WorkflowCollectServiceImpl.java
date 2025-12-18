package com.education.service.workflow.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.education.entity.workflow.WorkflowCollect;
import com.education.mapper.workflow.WorkflowCollectMapper;
import com.education.mapper.workflow.WorkflowPostMapper;
import com.education.service.workflow.WorkflowCollectService;
import com.education.vo.workflow.CollectRequestVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Slf4j
@Service
public class WorkflowCollectServiceImpl extends ServiceImpl<WorkflowCollectMapper, WorkflowCollect> implements WorkflowCollectService {

    @Autowired
    private WorkflowPostMapper workflowPostMapper;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    @Transactional
    public boolean toggleCollect(CollectRequestVO collectRequest) {
        try {
            // 检查是否已收藏
            WorkflowCollect existingCollect = baseMapper.getUserCollect(
                    collectRequest.getWorkId(),
                    collectRequest.getUserId()
            );

            boolean isCollected;

            if (existingCollect != null) {
                // 如果已收藏且要取消收藏
                if (!collectRequest.getCollect()) {
                    isCollected = this.removeById(existingCollect.getId());
                } else {
                    // 如果已收藏且要收藏（无需操作）
                    isCollected = true;
                }
            } else if (collectRequest.getCollect()) {
                // 如果未收藏且要收藏，创建新记录
                WorkflowCollect newCollect = new WorkflowCollect();
                newCollect.setWorkId(collectRequest.getWorkId());
                newCollect.setUserId(collectRequest.getUserId());
                newCollect.setCreateTime(LocalDateTime.now().format(formatter));

                isCollected = this.save(newCollect);
            } else {
                // 如果要取消收藏且记录不存在，返回成功
                isCollected = true;
            }

            if (isCollected) {
                // 更新作品的收藏数
                updateWorkCollectCount(collectRequest.getWorkId());
            }

            return isCollected;
        } catch (Exception e) {
            log.error("切换收藏状态失败", e);
            throw new RuntimeException("切换收藏状态失败", e);
        }
    }

    @Override
    public boolean checkUserCollect(String userId, Long workId) {
        try {
            Integer count = baseMapper.checkUserCollect(workId, userId);
            return count != null && count > 0;
        } catch (Exception e) {
            log.error("检查用户收藏状态失败", e);
            throw new RuntimeException("检查用户收藏状态失败", e);
        }
    }

    @Override
    public List<Long> getUserCollectWorkIds(String userId) {
        try {
            return baseMapper.getUserCollectWorkIds(userId);
        } catch (Exception e) {
            log.error("获取用户收藏作品列表失败", e);
            throw new RuntimeException("获取用户收藏作品列表失败", e);
        }
    }

    /**
     * 更新作品的收藏数（更新comfyui_work_detail表）
     */
    private void updateWorkCollectCount(Long workId) {
        try {
            long collectCount = this.count(new QueryWrapper<WorkflowCollect>()
                    .eq("work_id", workId));
            workflowPostMapper.updateCollectCount(workId, (int) collectCount);
        } catch (Exception e) {
            log.error("更新作品收藏数失败", e);
            throw new RuntimeException("更新作品收藏数失败", e);
        }
    }
}