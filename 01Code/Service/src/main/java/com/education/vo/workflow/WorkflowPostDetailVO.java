package com.education.vo.workflow;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 作品详情VO（适配现有数据库字段）
 */
@Data
@Schema(description = "作品详情信息")
public class WorkflowPostDetailVO {

    @Schema(description = "作品ID")
    private String id;

    @Schema(description = "作品名称")
    private String title;

    @Schema(description = "工作流快照（JSON格式）")
    private String content;

    @Schema(description = "作者ID")
    private String authorId;

    @Schema(description = "作者名称")
    private String authorName;

    @Schema(description = "作者头像")
    private String authorAvatar;

    @Schema(description = "作品主图URL")
    private String coverImage;

    @Schema(description = "作品标签，多个用逗号分隔")
    private String tags;

    @Schema(description = "正向提示词")
    private String positivePrompt;

    @Schema(description = "反向提示词")
    private String negativePrompt;

    @Schema(description = "随机种子")
    private Long seed;

    @Schema(description = "可见性：0-隐藏，1-公开")
    private Integer status;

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

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

    @Schema(description = "当前用户是否已点赞")
    private Boolean isLiked = false;

    @Schema(description = "当前用户是否已收藏")
    private Boolean isCollected = false;

    @Schema(description = "当前用户是否已返图")
    private Boolean isFeedback = false;

    @Schema(description = "标签列表")
    private List<String> tagList;
}