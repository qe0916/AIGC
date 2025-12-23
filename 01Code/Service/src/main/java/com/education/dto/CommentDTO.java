package com.education.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;  // Spring Boot 3.x使用jakarta
import jakarta.validation.constraints.NotNull;   // Spring Boot 3.x使用jakarta

@Data
public class CommentDTO {
    @NotBlank(message = "评论内容不能为空")
    private String content;

    private Long parentId;  // 父评论ID（用于回复）

    @NotNull(message = "作品ID不能为空")
    private Long workId;

    private Long userId;  // 可以从token中获取，这里可选
}