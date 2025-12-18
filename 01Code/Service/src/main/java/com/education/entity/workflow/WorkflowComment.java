package com.education.entity.workflow;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 作品评论实体（对应comfyui_work_comment表）
 */
@Data
@TableName("comfyui_work_comment")
@Schema(description = "作品评论")
public class WorkflowComment {

    @TableId(value = "comment_id", type = IdType.AUTO)
    @Schema(description = "评论主键ID")
    private Long id;  // 改为Long类型

    @TableField("work_id")
    @Schema(description = "作品ID")
    private Long postId;  // 改为Long类型

    @TableField("user_name")
    @Schema(description = "评论人")
    private String userId;

    @TableField("parent_comment_id")
    @Schema(description = "父评论ID（0为根评论）")
    private Long parentId = 0L;  // 改为Long类型

    @TableField("comment_content")
    @Schema(description = "评论内容")
    private String content;

    @TableField("like_count")
    @Schema(description = "评论点赞量")
    private Integer likeCount = 0;

    @TableField("create_time")
    @Schema(description = "评论时间")
    private String createTime;

    @TableField(exist = false)
    @Schema(description = "回复数")
    private Integer replyCount = 0;

    @TableField(exist = false)
    @Schema(description = "是否删除")
    private Integer isDeleted = 0;
}