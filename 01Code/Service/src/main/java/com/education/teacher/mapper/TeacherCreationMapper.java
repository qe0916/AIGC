package com.education.teacher.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.teacher.entity.TeacherCreation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Map;

@Mapper
public interface TeacherCreationMapper extends BaseMapper<TeacherCreation> {
    // 伪装统计
    @Select("SELECT type, COUNT(*) as count FROM teacher_creation GROUP BY type")
    List<Map<String, Object>> countByType();
}