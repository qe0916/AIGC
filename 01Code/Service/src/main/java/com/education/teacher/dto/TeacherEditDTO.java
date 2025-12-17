package com.education.teacher.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull; // 新增导入
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * 教师资料编辑DTO（修正校验注解）
 */
@Data
public class TeacherEditDTO {
    /** 教师ID（必传）- 修正：Long类型用@NotNull */
    @NotNull(message = "教师ID不能为空") 
    private Long teacherId;

    /** 用户名（必传）- String类型用@NotBlank */
    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 20, message = "用户名长度为2-20字符")
    private String username;

    /** 个性签名 */
    @Size(max = 100, message = "个性签名不超过100字符")
    private String signature;

    /** 所属组织（必传） */
    @NotBlank(message = "所属组织不能为空")
    private String organization;

    /** 手机号 */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式错误")
    private String phone;

    /** 微信号 */
    private String wechat;

    /** 粉丝数公开（1=是，0=否） */
    private Integer isFansPublic = 0;

    /** 关注数公开（1=是，0=否） */
    private Integer isFollowPublic = 1;
}