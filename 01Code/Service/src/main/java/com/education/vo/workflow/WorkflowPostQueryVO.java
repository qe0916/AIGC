package com.education.vo.workflow;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 作品查询条件VO（适配现有数据库字段）
 */
@Data
@Schema(description = "作品查询条件")
public class WorkflowPostQueryVO {

    @Schema(description = "搜索关键词（可搜索作品名、提示词、标签）")
    private String keyword;

    @Schema(description = "作者ID")
    private String authorId;

    @Schema(description = "标签")
    private String tag;

    @Schema(description = "排序方式：latest-最新，hot-热门")
    private String sortBy = "latest";

    @Schema(description = "页码")
    private Integer page = 1;

    @Schema(description = "每页数量")
    private Integer pageSize = 10;

    @Schema(description = "可见性：0-隐藏，1-公开")
    private Integer visibility = 1;
}