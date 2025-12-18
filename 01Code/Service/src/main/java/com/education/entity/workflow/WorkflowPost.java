package com.education.entity.workflow;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * ComfyUI作品实体（对应comfyui_works表）
 */
@Data
@TableName("comfyui_works")
@Schema(description = "ComfyUI作品")
public class WorkflowPost {

    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "作品主键ID")
    private Long id;  // 改为Long类型，对应bigint

    @TableField("work_name")
    @Schema(description = "作品名称")
    private String title;

    @TableField("workflow_snap")
    @Schema(description = "工作流快照")
    private String content;

    @TableField("author")
    @Schema(description = "作者")
    private String authorId;

    @TableField("tags")
    @Schema(description = "作品标签（逗号分隔）")
    private String tags;

    @TableField("file_url")
    @Schema(description = "作品主图路径")
    private String coverImage;

    @TableField("prompt_positive")
    @Schema(description = "正向提示词")
    private String positivePrompt;

    @TableField("prompt_negative")
    @Schema(description = "反向提示词")
    private String negativePrompt;

    @TableField("seed")
    @Schema(description = "随机种子")
    private Long seed;

    @TableField("visibility")
    @Schema(description = "可见性（0-隐藏/1-公开）")
    private Integer status;

    @TableField("create_time")
    @Schema(description = "作品创建时间")
    private String createTime;

    @TableField("task_id")
    @Schema(description = "关联任务ID")
    private String taskId;

    // 新增字段（需要与comfyui_work_detail表关联查询）
    @TableField(exist = false)
    @Schema(description = "浏览量")
    private Integer viewCount = 0;

    @TableField(exist = false)
    @Schema(description = "点赞量")
    private Integer likeCount = 0;

    @TableField(exist = false)
    @Schema(description = "收藏量")
    private Integer collectCount = 0;

    @TableField(exist = false)
    @Schema(description = "下载量")
    private Integer downloadCount = 0;

    @TableField(exist = false)
    @Schema(description = "运行次数")
    private Integer runCount = 0;

    @TableField(exist = false)
    @Schema(description = "返图数")
    private Integer feedbackCount = 0;

    @TableField(exist = false)
    @Schema(description = "评论数")
    private Integer commentCount = 0;
}