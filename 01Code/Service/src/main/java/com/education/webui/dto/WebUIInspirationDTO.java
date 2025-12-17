package com.education.webui.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 灵感作品创建DTO
 */
@Data
public class WebUIInspirationDTO {

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotBlank(message = "作品标题不能为空")
    private String title;

    @NotBlank(message = "提示词不能为空")
    private String promptText;

    private String negativePrompt;

    @NotBlank(message = "图片URL不能为空")
    private String imageUrl;

    private String modelName;

    private String samplerName;

    private String styleTags; // 逗号分隔的风格标签

    private Integer isPublic = 1;
}
