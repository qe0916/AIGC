package com.education.vo.workflow;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 作品预览VO（适配现有数据库字段）
 */
@Data
@Schema(description = "作品预览信息")
public class WorkflowPostPreviewVO {

    @Schema(description = "作品ID")
    private String id;

    @Schema(description = "作品名称")
    private String title;

    @Schema(description = "作者ID")
    private String authorId;

    @Schema(description = "作者名称")
    private String authorName;

    @Schema(description = "作品主图URL")
    private String coverImage;

    @Schema(description = "作品标签，多个用逗号分隔")
    private String tags;

    @Schema(description = "下载量")
    private Integer downloadCount;

    @Schema(description = "点赞量")
    private Integer likeCount;

    @Schema(description = "收藏量")
    private Integer collectCount;

    @Schema(description = "运行次数")
    private Integer runCount;

    @Schema(description = "返图数")
    private Integer feedbackCount;

    @Schema(description = "评论数")
    private Integer commentCount;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "正向提示词摘要（前100字）")
    private String summary;

    @Schema(description = "当前用户是否已点赞")
    private Boolean isLiked = false;

    @Schema(description = "当前用户是否已收藏")
    private Boolean isCollected = false;
}