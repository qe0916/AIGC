package com.education.entity.User;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/*
 * 登录日志表
 * */
@Data
@TableName("user_login_log")
@Schema(description = "登录日志表")
public class LoginLog {
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键ID")
    private String id;

    @TableField("user_id")
    @Schema(description = "用户Id")
    private String userId;

    @TableField("login_time")
    @Schema(description = "登录时间")
    private Long LoginTime;

    @TableField(value = "login_ip",fill = FieldFill.INSERT)
    @Schema(description = "登录IP")
    private String LoginIp;

    @TableField("user_agent")
    @Schema(description = "用户浏览器代理")
    private String UserAgent;

    @TableField("device_type")
    @Schema(description = "设备类型")
    private String DeviceType;

    @TableField("login_status")
    @Schema(description = "登录状态")
    private Integer LoginStatus;

    @TableField("failure_reason")
    @Schema(description = "失败原因")
    private String FailureReason;

}
