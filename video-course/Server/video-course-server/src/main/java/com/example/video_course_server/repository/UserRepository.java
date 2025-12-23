package com.example.video_course_server.repository;

import com.example.video_course_server.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // 根据账号查找用户
    Optional<User> findByUserAccount(String userAccount);

    // 根据手机号查找用户
    Optional<User> findByPhone(String phone);

    // 根据账号和密码查找用户（用于登录）
    Optional<User> findByUserAccountAndPassword(String userAccount, String password);
}