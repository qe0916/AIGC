package com.example.video_course_server.repository;

import com.example.video_course_server.entity.Statistics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StatisticsRepository extends JpaRepository<Statistics, Long> {
    // 根据课程 ID 查询统计数据
    List<Statistics> findByCourseId(Long courseId);
}
