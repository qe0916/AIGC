package com.education.mapper.workflow;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.entity.workflow.WorkflowCollect;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface WorkflowCollectMapper extends BaseMapper<WorkflowCollect> {

    /**
     * 检查用户是否已收藏作品
     */
    @Select("SELECT COUNT(*) FROM work_collect WHERE work_id = #{workId} AND user_id = #{userId}")
    Integer checkUserCollect(@Param("workId") Long workId, @Param("userId") String userId);

    /**
     * 获取用户的收藏记录
     */
    @Select("SELECT * FROM work_collect WHERE work_id = #{workId} AND user_id = #{userId}")
    WorkflowCollect getUserCollect(@Param("workId") Long workId, @Param("userId") String userId);

    /**
     * 获取用户收藏的作品ID列表
     */
    @Select("SELECT work_id FROM work_collect WHERE user_id = #{userId} ORDER BY create_time DESC")
    List<Long> getUserCollectWorkIds(@Param("userId") String userId);
}