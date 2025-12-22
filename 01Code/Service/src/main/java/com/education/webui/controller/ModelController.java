package com.education.webui.controller;

import com.education.webui.entity.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 开发阶段直接放行的模型库接口
 */
@RestController
@RequestMapping("/api/webui")
@CrossOrigin(origins = "*")   // 允许前端跨域
public class ModelController {

    /**
     * 模型列表接口，无需登录即可访问
     */
    @GetMapping("/models")
    public List<Model> getModels() {
        List<Model> list = new ArrayList<>();
        list.add(new Model(1, "二次元风格模型 V3.2", "萌系二次元角色生成，支持多种画风切换，色彩鲜艳，细节丰富，支持自定义表情和动作",
                "https://picsum.photos/400/300?20", "二次元", 4.9, "125.8W", "2025-12-01"));
        list.add(new Model(2, "古风写实模型 Pro", "传统水墨风格与现代写实结合，意境悠远，支持山水、人物、建筑等多种古风场景生成",
                "https://picsum.photos/400/300?21", "古风", 4.8, "98.6W", "2025-11-28"));
        list.add(new Model(3, "赛博朋克霓虹模型", "未来科技感十足，霓虹色调鲜明，支持城市夜景、机械改造、科幻场景等生成",
                "https://picsum.photos/400/300?22", "赛博朋克", 4.7, "89.3W", "2025-11-25"));
        return list;
    }
}