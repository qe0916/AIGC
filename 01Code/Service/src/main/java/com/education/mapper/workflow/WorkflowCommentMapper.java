package com.education.mapper.workflow;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.entity.workflow.WorkflowComment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface WorkflowCommentMapper extends BaseMapper<WorkflowComment> {

    /**
     * 获取帖子的顶级评论列表
     */
    @Select("SELECT * FROM workflow_comment WHERE post_id = #{postId} AND parent_id = '0' AND is_deleted = 0 ORDER BY create_time DESC")
    List<WorkflowComment> selectTopCommentsByPostId(@Param("postId") String postId);

    /**
     * 获取评论的回复列表
     */
    @Select("SELECT * FROM workflow_comment WHERE parent_id = #{parentId} AND is_deleted = 0 ORDER BY create_time ASC")
    List<WorkflowComment> selectRepliesByParentId(@Param("parentId") String parentId);

    /**
     * 更新评论点赞数
     */
    @Update("UPDATE workflow_comment SET like_count = #{count} WHERE id = #{commentId}")
    void updateLikeCount(@Param("commentId") String commentId, @Param("count") Integer count);

    /**
     * 更新回复数
     */
    @Update("UPDATE workflow_comment SET reply_count = #{count} WHERE id = #{commentId}")
    void updateReplyCount(@Param("commentId") String commentId, @Param("count") Integer count);
}