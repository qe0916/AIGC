package com.education.student.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("student_info")
public class StudentInfo {
    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    
    @TableField("student_id")
    private Long studentId;
    
    @TableField("username")
    private String username;
    
    @TableField("avatar")
    private String avatar;
    
    @TableField("signature")
    private String signature;
    
    @TableField("role")
    private String role;
    
    @TableField("organization")
    private String organization;
    
    @TableField("phone")
    private String phone;
    
    @TableField("wechat")
    private String wechat;
    
    @TableField("is_fans_public")
    private Integer isFansPublic;
    
    @TableField("is_follow_public")
    private Integer isFollowPublic;
    
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}