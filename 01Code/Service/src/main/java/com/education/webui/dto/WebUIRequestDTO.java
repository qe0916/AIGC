package com.education.webui.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 文生图/图生图请求DTO
 */
@Data
public class WebUIRequestDTO {

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    private String sessionId;

    @NotBlank(message = "提示词不能为空")
    private String promptText;

    private String negativePrompt;

    private String modelName = "stable-diffusion-v1.5";

    private Integer steps = 20;

    private Double cfgScale = 7.5;

    private Long seed;

    private String samplerName = "Euler a";

    private Integer width = 512;

    private Integer height = 512;

    private Integer generateType = 1; // 1-文生图，2-图生图

    private String inputImageUrl; // 图生图时使用的输入图片URL
}
