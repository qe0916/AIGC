package com.education.mapper.workflow;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.entity.workflow.WorkflowLike;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface WorkflowLikeMapper extends BaseMapper<WorkflowLike> {

    /**
     * 检查用户是否已点赞作品
     */
    @Select("SELECT COUNT(*) FROM work_like WHERE work_id = #{workId} AND user_id = #{userId} AND status = 1")
    Integer checkUserLikeWork(@Param("workId") Long workId, @Param("userId") String userId);

    /**
     * 获取用户的点赞记录
     */
    @Select("SELECT * FROM work_like WHERE work_id = #{workId} AND user_id = #{userId}")
    WorkflowLike getUserLikeWork(@Param("workId") Long workId, @Param("userId") String userId);

    /**
     * 获取作品的点赞数
     */
    @Select("SELECT COUNT(*) FROM work_like WHERE work_id = #{workId} AND status = 1")
    Integer getWorkLikeCount(@Param("workId") Long workId);

    /**
     * 更新作品点赞状态
     */
    @Update("UPDATE work_like SET status = #{status} WHERE id = #{id}")
    void updateLikeStatus(@Param("id") Long id, @Param("status") Integer status);
}