package com.example.video_course_server.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "video_course_resources")
@Data
public class Resource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ResourceID")
    private Long resourceId;

    @Column(name = "CourseID", nullable = false)
    private Long courseId; // 外键引用 Course

    @Column(name = "Type", nullable = false, length = 50)
    private String type; // 资源类型

    @Column(name = "ResourceURL", length = 255)
    private String resourceUrl;

    @Column(name = "FileName", length = 255)
    private String fileName;

    @Column(name = "Description", columnDefinition = "TEXT")
    private String description;
}