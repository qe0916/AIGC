package com.example.video_course_server.repository;

import com.example.video_course_server.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // 自动拥有基本 CRUD 方法
    // 可以添加自定义方法，例如：
    List<Course> findByCategory(String category);
}