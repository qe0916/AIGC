package com.example.video_course_server.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "video_course_statistics")
@Data
public class Statistics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "StatID")
    private Long statId;

    @Column(name = "CourseID", nullable = false)
    private Long courseId; // 外键引用 Course

    @Column(name = "DataType", nullable = false, length = 100)
    private String dataType; // 统计类型

    @Column(name = "Value", columnDefinition = "JSON")
    private String value; // JSON 格式存储统计值

    @Column(name = "UpdatedAt", columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
    private LocalDateTime updatedAt; // 更新时间
}