package com.example.video_course_server.repository;

import com.example.video_course_server.entity.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
    // 根据源课程 ID 查询推荐课程
    List<Recommendation> findByCourseId(Long courseId);

    // 根据被推荐课程 ID 查询推荐关系
    List<Recommendation> findByRecommendedCourseId(Long recommendedCourseId);
}