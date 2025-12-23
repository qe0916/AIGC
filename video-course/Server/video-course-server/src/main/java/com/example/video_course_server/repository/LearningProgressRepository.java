package com.example.video_course_server.repository;

import com.example.video_course_server.entity.LearningProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LearningProgressRepository extends JpaRepository<LearningProgress, Long> {
    // 根据用户 ID 查询学习进度
    List<LearningProgress> findByUserId(Long userId);

    // 根据用户 ID 和章节 ID 查询特定用户的进度
    LearningProgress findByUserIdAndChapterId(Long userId, Long chapterId);
}