package com.example.video_course_server.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "video_course_graphs")
@Data
public class Graph {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GraphID")
    private Long graphId;

    @Column(name = "CourseID", nullable = false)
    private Long courseId; // 外键引用 Course

    @Enumerated(EnumType.STRING)
    @Column(name = "Type", nullable = false, columnDefinition = "ENUM('知识图谱','问题图谱','能力图谱')")
    private Type type; // 使用枚举

    @Column(name = "NodeInfo", columnDefinition = "JSON")
    private String nodeInfo; // JSON 格式存储节点信息

    public enum Type {
        知识图谱, 问题图谱, 能力图谱
    }
}