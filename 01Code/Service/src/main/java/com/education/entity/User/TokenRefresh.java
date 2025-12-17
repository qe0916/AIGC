package com.education.entity.User;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/*
 * Token刷新表
 * */
@Data
@TableName("user_token_refresh")
@Schema(description = "token刷新表")
public class TokenRefresh {
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键ID")
    private String id;

    @TableField("user_id")
    @Schema(description = "用户Id")
    private String userId;

    @TableField("token_value")
    @Schema(description = "令牌值")
    private String tokenValue;

    @TableField("generated_time")
    @Schema(description = "令牌生成时间")
    private Long generatedTime;

    @TableField("expiration_time")
    @Schema(description = "令牌过期时间")
    private Long expirationTime;
}

