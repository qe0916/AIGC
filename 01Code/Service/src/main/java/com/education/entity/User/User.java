package com.education.entity.User;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户实体类
 */
@Data
@TableName("user")
@Schema(description = "用户信息")
public class User {

    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键ID")
    private String id;

    @TableField("user_account") // 匹配数据库列名 user_account
    @Schema(description = "账号(学号/教师号)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String userAccount;

    @JsonIgnore  // 序列化时忽略密码字段
    @Schema(description = "登录密码", accessMode = Schema.AccessMode.READ_ONLY)
    private String password;

    @Schema(
            description = "用户角色: 0-管理员, 1-学生, 2-教师",
            allowableValues = {"0", "1", "2"}
    )
    private Integer userType;

    @TableField(value = "status", fill = FieldFill.INSERT)
    @Schema(
            description = "账号状态: 0-禁用, 1-启用",
            allowableValues = {"0", "1"},
            example = "1",
            defaultValue = "1"
    )
    private Integer status = 1;

    @TableField(exist = false) // 该字段仅内存使用，不映射到数据库
    @Schema(description = "认证令牌")
    private String token;

    @TableField("avatar") // 匹配数据库列名 avatar
    @Schema(description = "用户头像URL")
    private String avatar;

    // ========== 关键修改1：name → nickname（匹配数据库列名 nickname） ==========
    @TableField("nickname")
    @Schema(description = "用户昵称")
    private String nickname;

    // ========== 关键修改2：phoneNumber → phone（匹配数据库列名 phone） ==========
    @TableField("phone")
    @Schema(description = "手机号码")
    private String phone;

    // ========== 注释/删除数据库不存在的字段 ==========
    // @TableField("last_login_time")
    // @Schema(description = "最后登录时间")
    // private Long lastLoginTime;

    // @TableField(value = "create_time", fill = FieldFill.INSERT)
    // @Schema(description = "创建时间")
    // private Long createTime;

    // @TableField("remove_time")
    // @JsonIgnore
    // @Schema(hidden = true)
    // private Long removeTime;

    // @TableField(value = "is_remove", fill = FieldFill.INSERT)
    // @JsonIgnore
    // @Schema(hidden = true)
    // private Integer isRemove = 0;

    // @TableField("wei_id") // 数据库无该列，注释
    // @Schema(description = "微信登录的唯一标识")
    // private String weiId;

    // @TableField("email") // 数据库无该列，注释
    // @Schema(description = "邮箱")
    // private String email;

    // ========== 补充数据库存在的字段（可选，根据需求添加） ==========
    @TableField("create_time")
    @Schema(description = "创建时间")
    private String createTime; // 数据库是字符串格式，用String类型

    @TableField("update_time")
    @Schema(description = "更新时间")
    private String updateTime;
}