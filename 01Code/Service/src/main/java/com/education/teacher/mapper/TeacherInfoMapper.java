package com.education.teacher.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.education.teacher.entity.TeacherDataOverview;
import com.education.teacher.entity.TeacherInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 教师信息Mapper（字段完全匹配数据库表）
 */
@Mapper
public interface TeacherInfoMapper extends BaseMapper<TeacherInfo> {

    // 关键：给数据库字段加别名，匹配实体类属性名
    @Select("SELECT " +
            "id, " +
            "teacher_id AS teacherId, " +  // 强制映射teacherId
            "username, " +
            "avatar, " +
            "signature, " +
            "role, " +
            "organization, " +
            "phone, " +
            "wechat, " +
            "is_fans_public AS isFansPublic, " +  // 映射isFansPublic
            "is_follow_public AS isFollowPublic, " +  // 映射isFollowPublic
            "create_time AS createTime, " +  // 映射createTime
            "update_time AS updateTime " +  // 映射updateTime
            "FROM teacher_info WHERE teacher_id = #{teacherId}")
    TeacherInfo getInfoByTeacherId(@Param("teacherId") Long teacherId);

    // 同理修复数据概览的SQL
    @Select("SELECT " +
            "id, " +
            "teacher_id AS teacherId, " +
            "course_count AS courseCount, " +
            "resource_count AS resourceCount, " +
            "student_count AS studentCount, " +
            "pending_homework AS pendingHomework, " +
            "pending_exam AS pendingExam, " +
            "work_count AS workCount, " +
            "model_count AS modelCount, " +
            "workflow_count AS workflowCount, " +
            "note_count AS noteCount, " +
            "follow_count AS followCount, " +
            "fans_count AS fansCount, " +
            "like_collect_count AS likeCollectCount, " +
            "update_time AS updateTime " +
            "FROM teacher_data_overview WHERE teacher_id = #{teacherId}")
    TeacherDataOverview getDataByTeacherId(@Param("teacherId") Long teacherId);
}