package com.education.vo.workflow;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 点赞请求VO
 */
@Data
@Schema(description = "点赞请求参数")
public class LikeRequestVO {

    @Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private String userId;

    @Schema(description = "作品ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long targetId;

    @Schema(description = "操作类型：true-点赞，false-取消点赞")
    private Boolean like = true;
}