package com.education.student.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class StudentInfoDTO {
    
    private Long id;
    
    private Long studentId;
    
    private String username;
    
    private String avatar;
    
    private String signature;
    
    private String role;
    
    private String organization;
    
    private String phone;
    
    private String wechat;
    
    private Integer isFansPublic;
    
    private Integer isFollowPublic;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}