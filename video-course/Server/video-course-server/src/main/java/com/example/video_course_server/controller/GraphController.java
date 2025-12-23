package com.example.video_course_server.controller;

import com.example.video_course_server.dto.*;
import com.example.video_course_server.entity.Graph;
import com.example.video_course_server.service.GraphService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/graphs")
@CrossOrigin(origins = "*") // 允许跨域访问，根据实际情况调整
public class GraphController {

    @Autowired
    private GraphService graphService;

    /**
     * 获取课程的所有图谱数据
     * GET /api/graphs/course/{courseId}
     *
     * 对应CourseKnowledgeGraph.vue组件的数据需求
     *
     * @param courseId 课程ID
     * @return 所有图谱数据
     */
    @GetMapping("/course/{courseId}")
    public ResponseEntity<Map<String, Object>> getCourseGraphs(@PathVariable Long courseId) {
        try {
            CourseGraphResponseDTO responseDTO = graphService.getCourseGraphs(courseId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", responseDTO);
            response.put("message", "获取图谱数据成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "获取图谱数据失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 获取特定类型的图谱数据
     * GET /api/graphs/course/{courseId}/type/{type}
     *
     * @param courseId 课程ID
     * @param type 图谱类型 (knowledge/question/ability)
     * @return 图谱数据
     */
    @GetMapping("/course/{courseId}/type/{type}")
    public ResponseEntity<Map<String, Object>> getGraphByType(
            @PathVariable Long courseId,
            @PathVariable String type) {
        try {
            GraphDataDTO graphData = graphService.getGraphByType(courseId, type);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", graphData);
            response.put("message", "获取" + getTypeChineseName(type) + "数据成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "获取图谱数据失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 获取节点详情
     * GET /api/graphs/node/detail
     *
     * @param nodeId 节点ID
     * @param type 图谱类型
     * @param courseId 课程ID
     * @return 节点详情
     */
    @GetMapping("/node/detail")
    public ResponseEntity<Map<String, Object>> getNodeDetail(
            @RequestParam String nodeId,
            @RequestParam String type,
            @RequestParam Long courseId) {
        try {
            GraphNodeDetailDTO nodeDetail = graphService.getNodeDetail(nodeId, type, courseId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", nodeDetail);
            response.put("message", "获取节点详情成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "获取节点详情失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 搜索图谱节点
     * GET /api/graphs/search
     *
     * @param courseId 课程ID
     * @param keyword 搜索关键词
     * @return 搜索结果
     */
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchNodes(
            @RequestParam Long courseId,
            @RequestParam String keyword) {
        try {
            java.util.List<GraphNodeDTO> results = graphService.searchNodes(courseId, keyword);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", results);
            response.put("count", results.size());
            response.put("message", "搜索完成，找到 " + results.size() + " 个结果");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "搜索失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 创建新的图谱
     * POST /api/graphs
     *
     * @param graph 图谱实体
     * @return 创建结果
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createGraph(@RequestBody Graph graph) {
        try {
            Graph savedGraph = graphService.updateGraph(graph);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", savedGraph);
            response.put("message", "创建图谱成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "创建图谱失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 更新图谱
     * PUT /api/graphs/{graphId}
     *
     * @param graphId 图谱ID
     * @param graph 更新数据
     * @return 更新结果
     */
    @PutMapping("/{graphId}")
    public ResponseEntity<Map<String, Object>> updateGraph(
            @PathVariable Long graphId,
            @RequestBody Graph graph) {
        try {
            graph.setGraphId(graphId);
            Graph updatedGraph = graphService.updateGraph(graph);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", updatedGraph);
            response.put("message", "更新图谱成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "更新图谱失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 删除图谱
     * DELETE /api/graphs/{graphId}
     *
     * @param graphId 图谱ID
     * @return 删除结果
     */
    @DeleteMapping("/{graphId}")
    public ResponseEntity<Map<String, Object>> deleteGraph(@PathVariable Long graphId) {
        try {
            graphService.deleteGraph(graphId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "删除图谱成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "删除图谱失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    /**
     * 获取图谱统计信息
     * GET /api/graphs/course/{courseId}/statistics
     *
     * @param courseId 课程ID
     * @return 统计信息
     */
    @GetMapping("/course/{courseId}/statistics")
    public ResponseEntity<Map<String, Object>> getGraphStatistics(@PathVariable Long courseId) {
        try {
            CourseGraphResponseDTO responseDTO = graphService.getCourseGraphs(courseId);

            // 计算统计信息
            Map<String, Object> statistics = new HashMap<>();
            statistics.put("totalGraphs", responseDTO.getAllGraphs() != null ?
                    responseDTO.getAllGraphs().size() : 0);
            statistics.put("knowledgeNodes", countNodes(responseDTO.getKnowledgeGraph()));
            statistics.put("questionNodes", countNodes(responseDTO.getQuestionGraph()));
            statistics.put("abilityNodes", countNodes(responseDTO.getAbilityGraph()));
            statistics.put("totalNodes", countNodes(responseDTO.getKnowledgeGraph()) +
                    countNodes(responseDTO.getQuestionGraph()) +
                    countNodes(responseDTO.getAbilityGraph()));

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("data", statistics);
            response.put("message", "获取统计信息成功");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "获取统计信息失败: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    // 辅助方法
    private String getTypeChineseName(String type) {
        switch (type) {
            case "knowledge": return "知识图谱";
            case "question": return "问题图谱";
            case "ability": return "能力图谱";
            default: return "图谱";
        }
    }

    private int countNodes(GraphDataDTO graph) {
        return (graph != null && graph.getNodes() != null) ? graph.getNodes().size() : 0;
    }
}