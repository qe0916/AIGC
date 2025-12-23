package com.example.video_course_server.repository;

import com.example.video_course_server.entity.Interaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InteractionRepository extends JpaRepository<Interaction, Long> {
    // 根据课程 ID 查询互动
    List<Interaction> findByCourseId(Long courseId);

    // 根据课程 ID 和父级 ID 查询讨论下的回复
    List<Interaction> findByCourseIdAndParentId(Long courseId, Long parentId);

    // 根据发布者 ID 查询互动
    List<Interaction> findByPublisherId(Long publisherId);
}
