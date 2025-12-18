package com.education.teacher.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 教师资源收藏表
 */
@Data
@TableName("teacher_collection")
public class TeacherCollection {
    private Long id;
    private Long teacherId;
    private String targetType; // course/resource/work
    private Long targetId;
    private String folderName; // 收藏夹名称
    private LocalDateTime collectTime;
}