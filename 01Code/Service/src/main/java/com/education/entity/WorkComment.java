package com.education.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.util.Date;

@Data
@TableName("work_comment")
public class WorkComment {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long workId;
    private Long userId;
    private String content;
    private Integer likeCount;
    private Integer replyCount;
    private Date createTime;
}