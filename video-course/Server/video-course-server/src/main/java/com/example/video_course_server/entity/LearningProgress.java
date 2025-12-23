package com.example.video_course_server.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "video_course_learning_progress")
@Data
public class LearningProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RecordID")
    private Long recordId;

    @Column(name = "UserID", nullable = false)
    private Long userId; // 外键引用 user.id

    @Column(name = "ChapterID", nullable = false)
    private Long chapterId; // 外键引用 Chapter

    @Column(name = "LastPlayedPosition", columnDefinition = "INT DEFAULT 0")
    private Integer lastPlayedPosition = 0;

    @Enumerated(EnumType.STRING)
    @Column(name = "Status", columnDefinition = "ENUM('未学习','正在学习','已学习') DEFAULT '未学习'")
    private Status status = Status.未学习; // 使用枚举

    public enum Status {
        未学习, 正在学习, 已学习
    }
}