package com.example.video_course_server.repository;

import com.example.video_course_server.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, Long> {
    // 根据课程 ID 查询资源
    List<Resource> findByCourseId(Long courseId);
}