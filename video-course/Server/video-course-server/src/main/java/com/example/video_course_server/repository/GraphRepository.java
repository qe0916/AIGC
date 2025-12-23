package com.example.video_course_server.repository;

import com.example.video_course_server.entity.Graph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GraphRepository extends JpaRepository<Graph, Long> {
    // 根据课程 ID 查询图谱
    List<Graph> findByCourseId(Long courseId);

    // 根据课程 ID 和类型查询图谱
    List<Graph> findByCourseIdAndType(Long courseId, String type);
}