package com.example.video_course_server.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "video_course_recommendations")
@Data
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RecID")
    private Long recId;

    @Column(name = "CourseID", nullable = false)
    private Long courseId; // 源课程

    @Column(name = "RecommendedCourseID", nullable = false)
    private Long recommendedCourseId; // 推荐课程
}