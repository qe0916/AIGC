package com.example.video_course_server.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "video_course_courses")
@Data
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CourseID")
    private Long courseId;

    @Column(name = "CoverImageURL", length = 255)
    private String coverImageUrl;

    @Column(name = "CourseName", nullable = false, length = 255)
    private String courseName;

    @Column(name = "Category", length = 100)
    private String category;

    @Column(name = "LeaderID")
    private Long leaderId; // 对应 teacher_info.id

    @Column(name = "Semester", length = 50)
    private String semester;

    @Column(name = "Credit")
    private Integer credit;

    @Column(name = "Hours")
    private Integer hours;

    @Column(name = "Likes", columnDefinition = "INT DEFAULT 0")
    private Integer likes = 0;

    @Column(name = "Favorites", columnDefinition = "INT DEFAULT 0")
    private Integer favorites = 0;

    @Column(name = "Views", columnDefinition = "BIGINT DEFAULT 0")
    private Long views = 0L;

    @Column(name = "Enrollments", columnDefinition = "INT DEFAULT 0")
    private Integer enrollments = 0;

    @Column(name = "Interactions", columnDefinition = "INT DEFAULT 0")
    private Integer interactions = 0;

    @Column(name = "AbilityGoalsCount", columnDefinition = "INT DEFAULT 0")
    private Integer abilityGoalsCount = 0;

    @Column(name = "QuestionsCount", columnDefinition = "INT DEFAULT 0")
    private Integer questionsCount = 0;

    @Column(name = "KnowledgePointsCount", columnDefinition = "INT DEFAULT 0")
    private Integer knowledgePointsCount = 0;

    @Column(name = "ResourcesCount", columnDefinition = "INT DEFAULT 0")
    private Integer resourcesCount = 0;
}