package com.example.video_course_server.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "teacher") // 指定数据库表名
@Data
public class TeacherInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 教师记录ID

    @Column(name = "teacher_id")
    private Long teacherId; // 教师编号（工号）

    @Column(name = "username", length = 50)
    private String username; // 教师姓名

    @Column(name = "avatar", length = 255)
    private String avatar; // 头像链接

    @Column(name = "signature", length = 200)
    private String signature; // 个人简介或签名

    @Column(name = "role", length = 50)
    private String role; // 角色（如 "teacher"）

    @Column(name = "organization", length = 100)
    private String organization; // 所属学校/机构名称

    @Column(name = "phone", length = 20)
    private String phone; // 联系电话

    @Column(name = "wechat", length = 50)
    private String wechat; // 微信昵称或 ID

    @Column(name = "is_fans_public")
    private Integer isFansPublic; // 是否公开粉丝数：1=是，0=否

    @Column(name = "is_follow_public")
    private Integer isFollowPublic; // 是否公开关注者信息：1=是，0=否

    @Column(name = "create_time")
    private LocalDateTime createTime; // 创建时间

    @Column(name = "update_time")
    private LocalDateTime updateTime; // 更新时间
}