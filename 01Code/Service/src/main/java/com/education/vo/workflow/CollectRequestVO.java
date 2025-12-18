package com.education.vo.workflow;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 收藏请求VO
 */
@Data
@Schema(description = "收藏请求参数")
public class CollectRequestVO {

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private String userId;

    @Schema(description = "作品ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long workId;

    @Schema(description = "操作类型：true-收藏，false-取消收藏")
    private Boolean collect = true;
}