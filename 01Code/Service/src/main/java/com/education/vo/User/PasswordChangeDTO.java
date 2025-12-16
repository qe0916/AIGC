package com.education.vo.User;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public  class PasswordChangeDTO {
    @Schema(description = "原密码", required = true)
    private String oldPassword;

    @Schema(description = "新密码", required = true)
    private String newPassword;
}

