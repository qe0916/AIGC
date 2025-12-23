package com.comfyui.controller;

import com.comfyui.dto.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.management.ManagementFactory;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/")
    public Result<?> root() {
        return Result.success(Map.of(
                "message", "ComfyUI Backend API",
                "version", "1.0.0",
                "status", "ok"
        ));
    }

    @GetMapping("/api")
    public Result<?> api() {
        return Result.success(Map.of(
                "message", "ComfyUI Backend API",
                "version", "1.0.0",
                "status", "ok"
        ));
    }

    @GetMapping("/api/")
    public Result<?> apiTrailing() {
        return Result.success(Map.of(
                "message", "ComfyUI Backend API",
                "version", "1.0.0",
                "status", "ok"
        ));
    }

    @GetMapping("/health")
    public Result<?> health() {
        return Result.success(Map.of(
                "status", "ok",
                "timestamp", System.currentTimeMillis(),
                "uptime", ManagementFactory.getRuntimeMXBean().getUptime()
        ));
    }
}
