package com.education.webui.entity;

import lombok.Data;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 作品收藏关系实体类
 * 对应数据库表：webui_collection
 */
@Entity
@Table(name = "webui_collection")
@Data
public class WebUICollection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "inspiration_id")
    private Long inspirationId;

    @Column(name = "history_id")
    private Long historyId;

    @Column(name = "collect_type")
    private Integer collectType = 1;

    @Column(name = "collect_time")
    private LocalDateTime collectTime;
}