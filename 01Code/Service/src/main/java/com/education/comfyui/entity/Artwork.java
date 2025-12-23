package com.comfyui.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * 作品实体
 */
@Data
@Entity
@Table(name = "artworks")
public class Artwork {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "artwork_id", unique = true, nullable = false, length = 36)
    private String artworkId;

    @Column(name = "task_id", nullable = false, length = 36)
    private String taskId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "image_url", columnDefinition = "TEXT", nullable = false)
    private String imageUrl;

    @Column(columnDefinition = "JSON")
    private String metadata;

    @Column(name = "is_public", columnDefinition = "TINYINT DEFAULT 0")
    private Boolean isPublic = false;

    @Column(name = "is_deleted", columnDefinition = "TINYINT DEFAULT 0")
    private Boolean isDeleted = false;


    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
