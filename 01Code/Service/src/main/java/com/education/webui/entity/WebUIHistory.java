package com.education.webui.entity;

import lombok.Data;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 用户生成历史记录实体类
 * 对应数据库表：webui_history
 */
@Entity
@Table(name = "webui_history")
@Data
public class WebUIHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "session_id", length = 50)
    private String sessionId;

    @Column(name = "prompt_text", nullable = false, columnDefinition = "TEXT")
    private String promptText;

    @Column(name = "negative_prompt", columnDefinition = "TEXT")
    private String negativePrompt;

    @Column(name = "image_url", nullable = false, length = 500)
    private String imageUrl;

    @Column(name = "params_json", columnDefinition = "TEXT")
    private String paramsJson;

    @Column(name = "generate_type")
    private Integer generateType = 1;

    @Column(name = "generate_time")
    private LocalDateTime generateTime;

    @Column(name = "is_collected")
    private Integer isCollected = 0;

    @Column(name = "status")
    private Integer status = 1;
}
