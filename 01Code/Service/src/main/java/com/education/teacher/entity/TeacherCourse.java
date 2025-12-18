package com.education.teacher.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 教师课程实体（用于我的课堂/学堂）
 */
@Data
@TableName("teacher_course")
public class TeacherCourse {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long teacherId;
    private String courseName;
    private String coverUrl;
    private Integer studentCount; // 选课人数
    private Integer progress;     // 学习进度 (0-100)
    private String term;          // 学期
    private LocalDateTime createTime;
}