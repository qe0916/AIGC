package com.education.teacher.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 教师基础信息表实体
 */
@Data
@TableName("teacher_info")
public class TeacherInfo {
    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 关联用户表ID */
    private Long teacherId;
    /** 用户名 */
    private String username;
    /** 头像URL */
    private String avatar;
    /** 个性签名 */
    private String signature;
    /** 角色（固定teacher） */
    private String role;
    /** 所属组织 */
    private String organization;
    /** 手机号 */
    private String phone;
    /** 微信号 */
    private String wechat;
    /** 是否公开粉丝列表（1=是，0=否） */
    private Integer isFansPublic;
    /** 是否公开关注列表（1=是，0=否） */
    private Integer isFollowPublic;
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}