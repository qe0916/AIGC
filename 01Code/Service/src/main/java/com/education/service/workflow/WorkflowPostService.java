package com.education.service.workflow;

import com.baomidou.mybatisplus.extension.service.IService;
import com.education.entity.workflow.WorkflowPost;
import com.education.vo.workflow.WorkflowPostPreviewVO;
import com.education.vo.workflow.WorkflowPostDetailVO;
import com.education.vo.workflow.WorkflowPostQueryVO;

import java.util.List;

public interface WorkflowPostService extends IService<WorkflowPost> {

    /**
     * 获取作品预览列表（根据数据库现有字段）
     */
    List<WorkflowPostPreviewVO> getPostPreviewList(WorkflowPostQueryVO queryVO);

    /**
     * 获取作品详情（包含统计信息）
     */
    WorkflowPostDetailVO getPostDetail(String postId);

    /**
     * 增加浏览量（实际上是增加下载量，对应数据库download_count字段）
     */
    void increaseViewCount(String postId);

    /**
     * 根据标签获取作品（原getPostsByType改为getPostsByTag）
     */
    List<WorkflowPostPreviewVO> getPostsByTag(String tag, String sortBy);

    /**
     * 根据作者获取作品
     */
    List<WorkflowPostPreviewVO> getPostsByAuthor(String authorId, String sortBy);

    /**
     * 获取最新作品
     */
    List<WorkflowPostPreviewVO> getLatestPosts(int limit);
}