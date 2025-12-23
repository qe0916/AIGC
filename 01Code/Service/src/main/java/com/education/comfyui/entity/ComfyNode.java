package com.comfyui.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * ComfyUI节点数据实体
 */
@Data
@Entity
@Table(name = "comfy_nodes")
public class ComfyNode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 100)
    private String name;

    @Column(name = "display_name", length = 200)
    private String displayName;

    @Column(length = 50)
    private String category;

    @Column(name = "input_schema", columnDefinition = "JSON")
    private String inputSchema;

    @Column(name = "output_types", columnDefinition = "JSON")
    private String outputTypes;

    @Column(name = "is_enabled", columnDefinition = "TINYINT DEFAULT 1")
    private Boolean isEnabled = true;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
