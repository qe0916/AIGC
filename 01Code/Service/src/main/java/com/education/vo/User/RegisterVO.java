package com.education.vo.User;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 用户注册请求参数
 */
@Data
@Schema(description = "用户注册请求参数")
public class RegisterVO {

    @Schema(
            description = "用户账号",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "账号不能为空")
    private String account;

    @Schema(
            description = "登录密码",
            requiredMode = Schema.RequiredMode.REQUIRED,
            minLength = 6,
            maxLength = 20
    )
    @NotBlank(message = "密码不能为空")
    private String password;

    @Schema(
            description = "用户角色：0-管理员, 1-学生, 2-教师",
            allowableValues = {"0", "1", "2"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "角色不能为空")
    private Integer role;
}
