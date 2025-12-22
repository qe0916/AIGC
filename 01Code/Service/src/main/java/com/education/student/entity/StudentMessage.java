package com.education.student.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("student_message")
public class StudentMessage {
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @TableField("student_id")
    private Long studentId;
    
    @TableField("msg_type")
    private String msgType;
    
    @TableField("source_user_id")
    private Long sourceUserId;
    
    @TableField("source_nickname")
    private String sourceNickname;
    
    @TableField("target_type")
    private String targetType;
    
    @TableField("target_id")
    private Long targetId;
    
    @TableField("content")
    private String content;
    
    @TableField("is_read")
    private Integer isRead;
    
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}