package com.education.student.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("student_collection")
public class StudentCollection {
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @TableField("student_id")
    private Long studentId;
    
    @TableField("collect_type")
    private String collectType;
    
    @TableField("target_id")
    private Long targetId;
    
    @TableField("collect_time")
    private LocalDateTime collectTime;
    
    @TableField("is_deleted")
    private Integer isDeleted;
}