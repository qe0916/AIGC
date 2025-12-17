package com.education.entity.User;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@TableName("v_code")
@Schema(description = "验证码")
public class VCode {
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键ID")
    private String id;

    @TableField("v_code")
    @Schema(description = "验证码")
    private String vCode;

    @TableField("count")
    @Schema(description = "尝试次数")
    private Integer count;

    @TableField("client_ip")
    @Schema(description = "客户端IP")
    private String clientIp;


    @TableField("login_name")
    @Schema(description = "登录用户名")
    private String loginName;

    @TableField("create_time")
    @Schema(description = "创建时间")
    private Long createTime;

    private Long expireTime;

}