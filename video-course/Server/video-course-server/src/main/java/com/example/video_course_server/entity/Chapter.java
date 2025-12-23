package com.example.video_course_server.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "video_course_chapters")
@Data
public class Chapter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ChapterID")
    private Long chapterId;

    @Column(name = "CourseID", nullable = false)
    private Long courseId; // 外键引用 Course

    @Column(name = "ChapterName", nullable = false, length = 255)
    private String chapterName;

    @Column(name = "VideoURL", length = 255)
    private String videoUrl;

    @Column(name = "ResourceLinks", columnDefinition = "JSON")
    private String resourceLinks; // JSON 格式存储资源链接

    @Column(name = "AssignmentsInfo", columnDefinition = "TEXT")
    private String assignmentsInfo; // 作业/考试信息描述

    // 可选：与 Course 建立关联（如果需要）
    // @JsonBackReference // 避免无限递归
    // @ManyToOne(fetch = FetchType.LAZY)
    // @JoinColumn(name = "CourseID", insertable = false, updatable = false)
    // private Course course;
}