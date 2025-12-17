package com.education.webui.entity;

import lombok.Data;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 灵感库作品实体类
 * 对应数据库表：webui_inspiration
 */
@Entity
@Table(name = "webui_inspiration")
@Data
public class WebUIInspiration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "prompt_text", nullable = false, columnDefinition = "TEXT")
    private String promptText;

    @Column(name = "negative_prompt", columnDefinition = "TEXT")
    private String negativePrompt;

    @Column(name = "image_url", nullable = false, length = 500)
    private String imageUrl;

    @Column(name = "image_width")
    private Integer imageWidth = 512;

    @Column(name = "image_height")
    private Integer imageHeight = 512;

    @Column(name = "model_name", length = 100)
    private String modelName;

    @Column(name = "steps")
    private Integer steps = 20;

    @Column(name = "cfg_scale")
    private Double cfgScale = 7.5;

    @Column(name = "seed")
    private Long seed;

    @Column(name = "sampler_name", length = 50)
    private String samplerName;

    @Column(name = "style_tags", length = 200)
    private String styleTags;

    @Column(name = "like_count")
    private Integer likeCount = 0;

    @Column(name = "collect_count")
    private Integer collectCount = 0;

    @Column(name = "is_public")
    private Integer isPublic = 1;

    @Column(name = "status")
    private Integer status = 1;

    @Column(name = "create_time")
    private LocalDateTime createTime;

    @Column(name = "update_time")
    private LocalDateTime updateTime;
}