package com.example.video_course_server.repository;

import com.example.video_course_server.entity.Chapter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChapterRepository extends JpaRepository<Chapter, Long> {
    // 根据课程 ID 查询章节
    List<Chapter> findByCourseId(Long courseId);
}