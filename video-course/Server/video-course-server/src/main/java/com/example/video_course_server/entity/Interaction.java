package com.example.video_course_server.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "video_course_interactions")
@Data
public class Interaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "InteractionID")
    private Long interactionId;

    @Column(name = "CourseID", nullable = false)
    private Long courseId; // 外键引用 Course

    @Column(name = "PublisherID", nullable = false)
    private Long publisherId; // 外键引用 user.id

    @Column(name = "ParentID")
    private Long parentId; // 自关联，用于回复

    @Column(name = "Content", nullable = false, columnDefinition = "TEXT")
    private String content; // 互动内容

    @Column(name = "Timestamp", columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime timestamp; // 发布时间


}