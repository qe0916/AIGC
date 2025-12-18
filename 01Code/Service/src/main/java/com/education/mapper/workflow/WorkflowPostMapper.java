package com.education.mapper.workflow;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.entity.workflow.WorkflowPost;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface WorkflowPostMapper extends BaseMapper<WorkflowPost> {

    /**
     * 获取作品详情（包含统计信息）
     */
    @Select("SELECT w.*, " +
            "d.download_count, d.like_count, d.collect_count, d.run_count, d.return_image_count as feedback_count, " +
            "(SELECT COUNT(*) FROM comfyui_work_comment c WHERE c.work_id = w.id) as comment_count " +
            "FROM comfyui_works w " +
            "LEFT JOIN comfyui_work_detail d ON w.id = d.work_id " +
            "WHERE w.id = #{postId}")
    WorkflowPost selectWithDetail(@Param("postId") Long postId);

    /**
     * 增加浏览量（需要更新comfyui_work_detail表）
     */
    @Update("UPDATE comfyui_work_detail SET download_count = download_count + 1 WHERE work_id = #{postId}")
    void increaseViewCount(@Param("postId") Long postId);

    /**
     * 更新点赞数（更新comfyui_work_detail表）
     */
    @Update("UPDATE comfyui_work_detail SET like_count = #{count} WHERE work_id = #{postId}")
    void updateLikeCount(@Param("postId") Long postId, @Param("count") Integer count);

    /**
     * 更新收藏数（更新comfyui_work_detail表）
     */
    @Update("UPDATE comfyui_work_detail SET collect_count = #{count} WHERE work_id = #{postId}")
    void updateCollectCount(@Param("postId") Long postId, @Param("count") Integer count);

    /**
     * 更新返图数（更新comfyui_work_detail表）
     */
    @Update("UPDATE comfyui_work_detail SET return_image_count = #{count} WHERE work_id = #{postId}")
    void updateFeedbackCount(@Param("postId") Long postId, @Param("count") Integer count);
}