package com.education.vo;

import lombok.Data;
import java.util.Date;
import java.util.List;

@Data
public class WorkVO {
    private Long id;
    private String taskId;
    private String workName;
    private String author;
    private String fileUrl;
    private String tags;
    private String workflowSnap;
    private String promptPositive;
    private String promptNegative;
    private Long seed;
    private Boolean visibility;
    private Date createTime;

    // WorkDetail字段
    private String detailImage;
    private Date publishTime;
    private Date updateTime;
    private Integer downloadCount;
    private Integer likeCount;
    private Integer collectCount;
    private Integer runCount;
    private Integer returnImageCount;

    // 额外字段
    private List<CommentVO> comments;
    private Boolean isLiked;  // 当前用户是否点赞
    private Boolean isCollected;  // 当前用户是否收藏
}