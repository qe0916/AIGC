package com.education.teacher.vo;

import lombok.Data;

@Data
public class CourseVO {
    private Long id;
    private String title;
    private String cover;
    private Integer progress;
    private String lastStudyTime;
    private String term;
    private String status; // learning/finished
}