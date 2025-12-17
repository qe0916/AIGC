package com.education.webui.dto;

import lombok.Data;
import jakarta.validation.constraints.NotNull;

/**
 * 收藏请求DTO
 */
@Data
public class CollectionRequestDTO {

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotNull(message = "作品ID不能为空")
    private Long targetId; // 作品ID（灵感作品ID或历史记录ID）

    @NotNull(message = "收藏类型不能为空")
    private Integer collectType; // 1-灵感作品，2-历史记录
}