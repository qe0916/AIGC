package com.education.teacher.vo;

import lombok.Data;

@Data
public class MessageVO {
    private Long id;
    private String type;                 // 对应msgType
    private String actionType;
    private String title;
    private String content;
    private String quoteContent;
    private String targetId;
    private String commentId;
    private String userId;
    private boolean isRead;              // 前端布尔类型
    private String time;                 // 格式化后的时间字符串
}