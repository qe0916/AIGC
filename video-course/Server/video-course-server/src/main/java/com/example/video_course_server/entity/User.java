package com.example.video_course_server.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "user") // 指定数据库表名
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 用户唯一标识

    @Column(name = "user_account", length = 50)
    private String userAccount; // 用户账号

    @Column(name = "phone", length = 20)
    private String phone; // 手机号码

    @Column(name = "password", length = 100)
    private String password; // 密码（加密后存储）

    @Column(name = "user_type")
    private Integer userType; // 用户类型：1=学生，2=教师，3=管理员

    @Column(name = "avatar", length = 255)
    private String avatar; // 头像 URL

    @Column(name = "nickname", length = 50)
    private String nickname; // 昵称

    @Column(name = "status")
    private Integer status; // 账户状态：1=正常，0=禁用

    @Column(name = "create_time")
    private LocalDateTime createTime; // 创建时间

    @Column(name = "update_time")
    private LocalDateTime updateTime; // 最后更新时间
}