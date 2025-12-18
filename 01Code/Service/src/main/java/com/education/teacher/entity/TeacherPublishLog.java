package com.education.teacher.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 教师发布记录实体
 * 专门记录已发布到公共区域的作品状态
 */
@Data
@TableName("teacher_publish_log")
public class TeacherPublishLog {
    private Long id;
    private Long teacherId;
    private Long creationId; // 关联创作ID
    private String publishTitle;
    private String auditStatus; // 审核状态：PASS/REJECT
    private Integer viewCount;  // 浏览量
    private Integer likeCount;  // 点赞量
    private LocalDateTime publishTime;
}