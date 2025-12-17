package com.education.teacher.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("teacher_message")
public class Message {
    @TableId(type = IdType.AUTO)
    private Long id;                     // 主键ID
    private Long teacherId;              // 接收消息的教师ID
    private String msgType;              // 消息类型（system/task/interact）
    private String actionType;           // 动作类型（like/collect/follow/comment等）
    private String title;                // 消息标题
    private String content;              // 消息内容
    private String quoteContent;         // 引用内容
    private String targetId;             // 关联目标ID
    private String commentId;            // 评论ID
    private String userId;               // 相关用户ID
    private Integer isRead;              // 是否已读（1=是，0=否）
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;    // 消息生成时间
}