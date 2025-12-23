package com.education.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.entity.WorkLike;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface WorkLikeMapper extends BaseMapper<WorkLike> {
    @Select("SELECT * FROM work_like WHERE work_id = #{workId} AND user_id = #{userId}")
    WorkLike selectByWorkAndUser(@Param("workId") Long workId, @Param("userId") Long userId);
}