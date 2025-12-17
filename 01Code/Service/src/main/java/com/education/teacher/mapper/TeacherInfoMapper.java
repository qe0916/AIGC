package com.education.teacher.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.teacher.entity.TeacherDataOverview;
import com.education.teacher.entity.TeacherInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 教师信息Mapper（字段完全匹配数据库表）
 */
@Mapper
public interface TeacherInfoMapper extends BaseMapper<TeacherInfo> {

    // 仅保留方法定义，SQL 移至 XML
    TeacherInfo getInfoByTeacherId(@Param("teacherId") Long teacherId);

    TeacherDataOverview getDataByTeacherId(@Param("teacherId") Long teacherId);
}