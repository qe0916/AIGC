package com.education.teacher.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 教师创作资产实体
 */
@Data
@TableName("teacher_creation")
public class TeacherCreation {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long teacherId;
    private String title;
    private String coverUrl;
    private String type; // image/video/model/workflow
    private String tool; // WebUI/ComfyUI
    private String status; // published/auditing/draft
    private String metaData; // JSON存储的prompt等参数
    private Integer likeCount;
    private Integer downloadCount;
    private LocalDateTime createTime;
}