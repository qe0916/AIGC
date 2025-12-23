package com.example.video_course_server.controller;

import com.example.video_course_server.entity.Statistics;
import com.example.video_course_server.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/statistics")
@CrossOrigin(origins = "*") // 允许前端跨域访问
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    /**
     * 根据课程ID获取所有统计数据
     */
    @GetMapping("/course/{courseId}")
    public ResponseEntity<Map<String, Object>> getStatisticsByCourseId(@PathVariable Long courseId) {
        List<Statistics> statisticsList = statisticsService.getStatisticsByCourseId(courseId);

        // 将数据按 dataType 分组，方便前端使用
        Map<String, Object> response = new HashMap<>();
        for (Statistics stat : statisticsList) {
            response.put(stat.getDataType(), parseValue(stat.getValue()));
        }

        return ResponseEntity.ok(response);
    }

    /**
     * 获取指定课程和统计类型的单个数据
     */
    @GetMapping("/course/{courseId}/{dataType}")
    public ResponseEntity<Map<String, Object>> getStatByCourseAndType(
            @PathVariable Long courseId,
            @PathVariable String dataType) {

        Statistics stat = statisticsService.getStatByCourseAndType(courseId, dataType);

        if (stat == null) {
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> response = new HashMap<>();
        response.put("dataType", stat.getDataType());
        response.put("value", parseValue(stat.getValue()));
        response.put("updatedAt", stat.getUpdatedAt());

        return ResponseEntity.ok(response);
    }

    /**
     * 获取所有课程的统计概览（可根据需要扩展）
     */
    @GetMapping("/overview")
    public ResponseEntity<List<Statistics>> getAllStatistics() {
        List<Statistics> allStats = statisticsService.getAllStatistics();
        return ResponseEntity.ok(allStats);
    }

    /**
     * 解析 JSON 字符串为 Java 对象
     */
    private Object parseValue(String jsonValue) {
        if (jsonValue == null || jsonValue.trim().isEmpty()) {
            return null;
        }

        try {
            // 如果是 JSON 对象（如知识点掌握率）
            if (jsonValue.startsWith("{") && jsonValue.endsWith("}")) {
                return jsonValue;
            }
            // 如果是数字（整数或小数）
            else if (jsonValue.matches("-?\\d+(\\.\\d+)?")) {
                if (jsonValue.contains(".")) {
                    return Double.parseDouble(jsonValue);
                } else {
                    return Long.parseLong(jsonValue);
                }
            }
            // 其他情况返回字符串
            else {
                return jsonValue;
            }
        } catch (Exception e) {
            // 解析失败时返回原始字符串
            return jsonValue;
        }
    }
}