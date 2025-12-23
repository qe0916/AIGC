package com.example.video_course_server.repository;

import com.example.video_course_server.entity.TeacherInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TeacherInfoRepository extends JpaRepository<TeacherInfo, Long> {
    // 根据教师编号查找
    Optional<TeacherInfo> findByTeacherId(Long teacherId);

    // 根据姓名查找
    Optional<TeacherInfo> findByUsername(String username);
}