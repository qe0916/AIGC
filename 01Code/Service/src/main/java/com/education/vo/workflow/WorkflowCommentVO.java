package com.education.vo.workflow;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 工作流评论VO
 */
@Data
@Schema(description = "工作流评论信息")
public class WorkflowCommentVO {

    @Schema(description = "评论ID")
    private String id;

    @Schema(description = "帖子ID")
    private String postId;

    @Schema(description = "用户ID")
    private String userId;

    @Schema(description = "用户昵称")
    private String userName;

    @Schema(description = "用户头像")
    private String userAvatar;

    @Schema(description = "父评论ID（0表示顶级评论）")
    private String parentId;

    @Schema(description = "父评论用户昵称（如果是回复评论）")
    private String parentUserName;

    @Schema(description = "评论内容")
    private String content;

    @Schema(description = "点赞数")
    private Integer likeCount;

    @Schema(description = "回复数")
    private Integer replyCount;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "当前用户是否已点赞")
    private Boolean isLiked = false;

    @Schema(description = "是否当前用户评论")
    private Boolean isOwn = false;

    @Schema(description = "回复列表")
    private List<WorkflowCommentVO> replies;
}