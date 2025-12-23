package com.example.video_course_server.controller;

import com.example.video_course_server.entity.Resource;
import com.example.video_course_server.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/resources")
@CrossOrigin(origins = "*") // 允许前端跨域访问
public class ResourcesController {

    @Autowired
    private ResourceService resourceService;

    /**
     * 根据课程ID获取所有资源
     * @param courseId 课程ID
     * @return 资源列表
     */
    @GetMapping("/course/{courseId}")
    public ResponseEntity<?> getResourcesByCourseId(@PathVariable Long courseId) {
        try {
            List<Resource> resources = resourceService.getResourcesByCourseId(courseId);

            // 转换数据格式以匹配前端需求
            List<Map<String, Object>> formattedResources = resources.stream().map(resource -> {
                Map<String, Object> map = new HashMap<>();
                map.put("id", resource.getResourceId());
                map.put("name", resource.getFileName());
                map.put("type", resource.getType());

                // 处理文件大小（这里需要实际文件大小，数据库中可能需要添加size字段）
                // 暂时模拟一个大小
                map.put("size", calculateFileSize(resource.getFileName()));

                // 处理时间（这里需要实际上传时间，数据库中可能需要添加uploadTime字段）
                // 暂时使用固定值
                map.put("time", "2024-01-01");

                // 添加其他可能需要的信息
                map.put("description", resource.getDescription());
                map.put("url", resource.getResourceUrl());

                return map;
            }).toList();

            return ResponseEntity.ok(formattedResources);

        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "获取资源失败: " + e.getMessage());
            error.put("code", "500");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * 根据资源类型筛选课程资源
     * @param courseId 课程ID
     * @param type 资源类型
     * @return 筛选后的资源列表
     */
    @GetMapping("/course/{courseId}/type/{type}")
    public ResponseEntity<?> getResourcesByCourseIdAndType(
            @PathVariable Long courseId,
            @PathVariable String type) {
        try {
            List<Resource> resources = resourceService.getResourcesByCourseIdAndType(courseId, type);
            return ResponseEntity.ok(resources);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "获取资源失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * 获取资源详情
     * @param resourceId 资源ID
     * @return 资源详情
     */
    @GetMapping("/{resourceId}")
    public ResponseEntity<?> getResourceById(@PathVariable Long resourceId) {
        try {
            Resource resource = resourceService.getResourceById(resourceId);
            if (resource == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "资源不存在"));
            }
            return ResponseEntity.ok(resource);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", "获取资源详情失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * 模拟计算文件大小的方法
     * 实际项目中应该从数据库获取真实文件大小
     */
    private String calculateFileSize(String fileName) {
        // 这里应该根据实际文件类型和大小返回
        // 暂时根据文件扩展名返回模拟大小
        if (fileName != null) {
            if (fileName.endsWith(".pdf") || fileName.endsWith(".docx")) {
                return "2.5 MB";
            } else if (fileName.endsWith(".mp4") || fileName.endsWith(".avi")) {
                return "15.3 MB";
            } else if (fileName.endsWith(".zip") || fileName.endsWith(".rar")) {
                return "8.7 MB";
            } else if (fileName.endsWith(".ppt") || fileName.endsWith(".pptx")) {
                return "5.2 MB";
            }
        }
        return "1.0 MB";
    }
}