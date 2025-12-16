package com.education.vo.User;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户登录请求参数
 */
@Data
@Schema(description = "用户登录请求参数")
public class LoginVO {

    /**
     * 用户账号
     */
    @Schema(
            description = "用户账号",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String account;

    /**
     * 登录密码
     */
    @Schema(
            description = "登录密码",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String password;

    /**
     * 用户角色
     */
    @Schema(
            description = "用户角色: 0-管理员, 1-学生, 2-教师",
            allowableValues = {"0", "1", "2"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer role;
    /**
     * 验证码
     */
    @Schema(description = "验证码(当需要验证码时必填)")
    private String captcha;

    @Schema(description = "获取验证码的TOKEN（响应体里面）")
    private String captchaToken; // 从验证码接口获取的JWT Token
}
