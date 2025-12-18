package com.education.mapper.workflow;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.entity.workflow.WorkflowFeedback;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface WorkflowFeedbackMapper extends BaseMapper<WorkflowFeedback> {

    /**
     * 获取帖子的返图列表
     */
    @Select("SELECT * FROM workflow_feedback WHERE post_id = #{postId} ORDER BY create_time DESC")
    List<WorkflowFeedback> selectByPostId(@Param("postId") String postId);

    /**
     * 更新返图点赞数
     */
    @Update("UPDATE workflow_feedback SET like_count = #{count} WHERE id = #{feedbackId}")
    void updateLikeCount(@Param("feedbackId") String feedbackId, @Param("count") Integer count);
}