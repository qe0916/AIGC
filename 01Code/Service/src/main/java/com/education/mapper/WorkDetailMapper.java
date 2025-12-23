package com.education.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.entity.WorkDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface WorkDetailMapper extends BaseMapper<WorkDetail> {
    WorkDetail selectByWorkId(@Param("workId") Long workId);

    @Update("UPDATE comfyui_work_detail SET like_count = like_count - 1 WHERE work_id = #{workId}")
    int decrementLikeCount(@Param("workId") Long workId);

    @Update("UPDATE comfyui_work_detail SET like_count = like_count + 1 WHERE work_id = #{workId}")
    int incrementLikeCount(@Param("workId") Long workId);
}