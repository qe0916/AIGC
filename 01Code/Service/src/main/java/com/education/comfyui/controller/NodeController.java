package com.comfyui.controller;

import com.comfyui.dto.Result;
import com.comfyui.service.ComfyNodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/nodes")
@RequiredArgsConstructor
public class NodeController {

    private final ComfyNodeService nodeService;

    /**
     * 获取所有节点（前端格式）
     */
    @GetMapping
    public Result<Map<String, Object>> getAllNodes() {
        Map<String, Object> nodes = nodeService.getAllNodesForFrontend();
        return Result.success(nodes);
    }

    /**
     * 获取默认节点
     */
    @GetMapping("/default")
    public Result<Map<String, Object>> getDefaultNodes() {
        Map<String, Object> nodes = nodeService.getDefaultNodes();
        return Result.success(nodes);
    }
}
