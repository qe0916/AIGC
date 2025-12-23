package com.education.vo;

import lombok.Data;
import java.util.Date;

@Data
public class CommentVO {
    private Long id;
    private Long workId;
    private Long userId;
    private String username;
    private String avatar;
    private String content;
    private Date createTime;
    private Integer likeCount;
    private Integer replyCount;
}