package com.education.vo.workflow;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 工作流返图VO
 */
@Data
@Schema(description = "工作流返图信息")
public class WorkflowFeedbackVO {

    @Schema(description = "返图ID")
    private String id;

    @Schema(description = "帖子ID")
    private String postId;

    @Schema(description = "用户ID")
    private String userId;

    @Schema(description = "用户昵称")
    private String userName;

    @Schema(description = "用户头像")
    private String userAvatar;

    @Schema(description = "图片URL")
    private String imageUrl;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "点赞数")
    private Integer likeCount;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "当前用户是否已点赞")
    private Boolean isLiked = false;

    @Schema(description = "是否当前用户返图")
    private Boolean isOwn = false;
}