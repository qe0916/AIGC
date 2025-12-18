package com.education.entity.workflow;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 作品返图实体（对应comfyui_work_return_image表）
 */
@Data
@TableName("comfyui_work_return_image")
@Schema(description = "作品返图")
public class WorkflowFeedback {

    @TableId(value = "return_id", type = IdType.AUTO)
    @Schema(description = "返图主键ID")
    private Long id;  // 改为Long类型

    @TableField("work_id")
    @Schema(description = "作品ID")
    private Long postId;  // 改为Long类型

    @TableField("publish_user")
    @Schema(description = "返图发布人")
    private String userId;

    @TableField("image_url")
    @Schema(description = "返图URL")
    private String imageUrl;

    @TableField("like_count")
    @Schema(description = "返图点赞量")
    private Integer likeCount = 0;

    @TableField("publish_time")
    @Schema(description = "返图发布时间")
    private String createTime;

    @TableField(exist = false)
    @Schema(description = "描述")
    private String description = "";
}