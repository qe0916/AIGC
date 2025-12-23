package com.example.video_course_server.service;

import com.example.video_course_server.dto.*;
import com.example.video_course_server.entity.Graph;
import com.example.video_course_server.repository.GraphRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class GraphService {

    @Autowired
    private GraphRepository graphRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 获取课程的所有图谱数据
     * @param courseId 课程ID
     * @return 课程图谱响应
     */
    public CourseGraphResponseDTO getCourseGraphs(Long courseId) {
        List<Graph> graphs = graphRepository.findByCourseId(courseId);

        CourseGraphResponseDTO response = new CourseGraphResponseDTO();
        List<GraphDataDTO> allGraphs = new ArrayList<>();

        // 按类型分组
        Map<String, List<Graph>> groupedGraphs = graphs.stream()
                .collect(Collectors.groupingBy(g -> g.getType().toString()));

        // 处理知识图谱
        if (groupedGraphs.containsKey("知识图谱")) {
            response.setKnowledgeGraph(processKnowledgeGraphs(groupedGraphs.get("知识图谱")));
        }

        // 处理问题图谱
        if (groupedGraphs.containsKey("问题图谱")) {
            response.setQuestionGraph(processQuestionGraphs(groupedGraphs.get("问题图谱")));
        }

        // 处理能力图谱
        if (groupedGraphs.containsKey("能力图谱")) {
            response.setAbilityGraph(processAbilityGraphs(groupedGraphs.get("能力图谱")));
        }

        // 处理所有图谱
        for (Graph graph : graphs) {
            GraphDataDTO graphData = GraphDataDTO.fromEntity(graph);

            try {
                // 解析JSON数据
                if (graph.getNodeInfo() != null && !graph.getNodeInfo().isEmpty()) {
                    Map<String, Object> rawData = objectMapper.readValue(graph.getNodeInfo(),
                            new TypeReference<Map<String, Object>>() {});
                    graphData.setRawData(rawData);

                    // 提取节点和边
                    extractNodesAndEdges(graphData, rawData, graph.getType().toString());
                }
            } catch (Exception e) {
                // JSON解析失败，使用默认数据
                graphData.setNodes(getDefaultNodes(graph.getType().toString()));
                graphData.setEdges(getDefaultEdges());
            }

            allGraphs.add(graphData);
        }

        response.setAllGraphs(allGraphs);
        return response;
    }

    /**
     * 获取特定类型的图谱
     * @param courseId 课程ID
     * @param type 图谱类型
     * @return 图谱数据
     */
    public GraphDataDTO getGraphByType(Long courseId, String type) {
        // 转换前端类型到数据库类型
        String dbType = convertToDbType(type);
        List<Graph> graphs = graphRepository.findByCourseIdAndType(courseId, dbType);

        if (graphs.isEmpty()) {
            return createDefaultGraph(courseId, type);
        }

        // 合并同一类型的多个图谱
        return mergeGraphsOfSameType(graphs, type);
    }

    /**
     * 获取节点详情
     * @param nodeId 节点ID
     * @param graphType 图谱类型
     * @param courseId 课程ID
     * @return 节点详情
     */
    public GraphNodeDetailDTO getNodeDetail(String nodeId, String graphType, Long courseId) {
        GraphNodeDetailDTO detail = new GraphNodeDetailDTO();
        detail.setId(nodeId);

        // 根据节点ID和类型设置不同数据
        switch (graphType) {
            case "knowledge":
                detail.setLabel(getKnowledgeNodeLabel(nodeId));
                detail.setDescription(getKnowledgeNodeDescription(nodeId));
                detail.setType("knowledge");
                break;
            case "question":
                detail.setLabel("问题节点：" + nodeId);
                detail.setDescription("这是一个问题节点，包含相关问题信息");
                detail.setType("question");
                break;
            case "ability":
                detail.setLabel("能力节点：" + nodeId);
                detail.setDescription("这是一个能力节点，表示特定的技能或能力");
                detail.setType("ability");
                break;
        }

        // 设置模拟数据
        detail.setProgress(Math.random() * 100);
        detail.setRelatedKnowledge((int) (Math.random() * 10));
        detail.setRelatedQuestions((int) (Math.random() * 8));
        detail.setVisitCount((int) (Math.random() * 100));
        detail.setAvgScore(Math.random() * 100);
        detail.setCompletionRate(Math.random() * 100);

        // 设置难度
        String[] difficulties = {"简单", "中等", "较难"};
        detail.setDifficulty(difficulties[(int) (Math.random() * difficulties.length)]);

        // 设置学习资源
        List<String> resources = Arrays.asList(
                "相关视频课程",
                "练习题库",
                "参考文档",
                "案例解析"
        );
        detail.setResources(resources);

        // 设置关联节点
        List<RelatedNodeDTO> relatedNodes = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            RelatedNodeDTO relatedNode = new RelatedNodeDTO();
            relatedNode.setId("related-" + i);
            relatedNode.setLabel("关联节点" + i);
            relatedNodes.add(relatedNode);
        }
        detail.setRelatedNodes(relatedNodes);

        // 设置学习建议
        List<String> recommendations = Arrays.asList(
                "建议先学习基础概念",
                "完成相关练习巩固理解",
                "观看案例分析视频",
                "参与讨论区交流"
        );
        detail.setRecommendations(recommendations);

        return detail;
    }

    /**
     * 搜索图谱节点
     * @param courseId 课程ID
     * @param keyword 关键词
     * @return 匹配的节点列表
     */
    public List<GraphNodeDTO> searchNodes(Long courseId, String keyword) {
        List<GraphNodeDTO> results = new ArrayList<>();

        // 获取课程所有图谱
        List<Graph> graphs = graphRepository.findByCourseId(courseId);

        for (Graph graph : graphs) {
            try {
                if (graph.getNodeInfo() != null && !graph.getNodeInfo().isEmpty()) {
                    Map<String, Object> rawData = objectMapper.readValue(graph.getNodeInfo(),
                            new TypeReference<Map<String, Object>>() {});

                    // 搜索节点
                    searchNodesInGraph(results, rawData, graph.getType().toString(), keyword);
                }
            } catch (Exception e) {
                // 忽略解析错误
            }
        }

        return results;
    }

    /**
     * 更新图谱数据
     * @param graph 图谱实体
     * @return 更新后的图谱
     */
    public Graph updateGraph(Graph graph) {
        return graphRepository.save(graph);
    }

    /**
     * 删除图谱
     * @param graphId 图谱ID
     */
    public void deleteGraph(Long graphId) {
        graphRepository.deleteById(graphId);
    }

    // 私有辅助方法

    private GraphDataDTO processKnowledgeGraphs(List<Graph> knowledgeGraphs) {
        if (knowledgeGraphs.isEmpty()) {
            return null;
        }

        // 合并所有知识图谱
        return mergeGraphsOfSameType(knowledgeGraphs, "knowledge");
    }

    private GraphDataDTO processQuestionGraphs(List<Graph> questionGraphs) {
        if (questionGraphs.isEmpty()) {
            return null;
        }

        // 合并所有问题图谱
        return mergeGraphsOfSameType(questionGraphs, "question");
    }

    private GraphDataDTO processAbilityGraphs(List<Graph> abilityGraphs) {
        if (abilityGraphs.isEmpty()) {
            return null;
        }

        // 合并所有能力图谱
        return mergeGraphsOfSameType(abilityGraphs, "ability");
    }

    private GraphDataDTO mergeGraphsOfSameType(List<Graph> graphs, String type) {
        GraphDataDTO mergedGraph = new GraphDataDTO();
        mergedGraph.setType(type);

        List<GraphNodeDTO> allNodes = new ArrayList<>();
        List<GraphEdgeDTO> allEdges = new ArrayList<>();

        for (Graph graph : graphs) {
            try {
                if (graph.getNodeInfo() != null && !graph.getNodeInfo().isEmpty()) {
                    Map<String, Object> rawData = objectMapper.readValue(graph.getNodeInfo(),
                            new TypeReference<Map<String, Object>>() {});

                    // 提取节点和边
                    List<GraphNodeDTO> nodes = extractNodes(rawData, type);
                    List<GraphEdgeDTO> edges = extractEdges(rawData);

                    allNodes.addAll(nodes);
                    allEdges.addAll(edges);
                }
            } catch (Exception e) {
                // 忽略解析错误
            }
        }

        mergedGraph.setNodes(allNodes);
        mergedGraph.setEdges(allEdges);

        return mergedGraph;
    }

    private List<GraphNodeDTO> extractNodes(Map<String, Object> rawData, String type) {
        List<GraphNodeDTO> nodes = new ArrayList<>();

        try {
            if (rawData.containsKey("nodes")) {
                List<Map<String, Object>> nodeList = (List<Map<String, Object>>) rawData.get("nodes");
                for (Map<String, Object> nodeMap : nodeList) {
                    GraphNodeDTO node = GraphNodeDTO.fromMap(nodeMap, type);
                    nodes.add(node);
                }
            }
        } catch (Exception e) {
            // 使用默认节点
            nodes = getDefaultNodes(type);
        }

        return nodes;
    }

    private List<GraphEdgeDTO> extractEdges(Map<String, Object> rawData) {
        List<GraphEdgeDTO> edges = new ArrayList<>();

        try {
            if (rawData.containsKey("edges")) {
                List<Map<String, Object>> edgeList = (List<Map<String, Object>>) rawData.get("edges");
                for (Map<String, Object> edgeMap : edgeList) {
                    GraphEdgeDTO edge = new GraphEdgeDTO();
                    edge.setFrom((String) edgeMap.get("from"));
                    edge.setTo((String) edgeMap.get("to"));
                    edges.add(edge);
                }
            }
        } catch (Exception e) {
            // 使用默认边
            edges = getDefaultEdges();
        }

        return edges;
    }

    private void extractNodesAndEdges(GraphDataDTO graphData, Map<String, Object> rawData, String type) {
        graphData.setNodes(extractNodes(rawData, type));
        graphData.setEdges(extractEdges(rawData));
    }

    private void searchNodesInGraph(List<GraphNodeDTO> results, Map<String, Object> rawData,
                                    String graphType, String keyword) {
        try {
            if (rawData.containsKey("nodes")) {
                List<Map<String, Object>> nodeList = (List<Map<String, Object>>) rawData.get("nodes");
                for (Map<String, Object> nodeMap : nodeList) {
                    String nodeName = (String) nodeMap.get("name");
                    if (nodeName != null && nodeName.toLowerCase().contains(keyword.toLowerCase())) {
                        GraphNodeDTO node = GraphNodeDTO.fromMap(nodeMap, graphType);
                        results.add(node);
                    }
                }
            }
        } catch (Exception e) {
            // 忽略搜索错误
        }
    }

    private String convertToDbType(String type) {
        switch (type) {
            case "knowledge": return "知识图谱";
            case "question": return "问题图谱";
            case "ability": return "能力图谱";
            default: return "知识图谱";
        }
    }

    private GraphDataDTO createDefaultGraph(Long courseId, String type) {
        GraphDataDTO graphData = new GraphDataDTO();
        graphData.setCourseId(courseId.toString());
        graphData.setType(type);
        graphData.setNodes(getDefaultNodes(type));
        graphData.setEdges(getDefaultEdges());
        return graphData;
    }

    private List<GraphNodeDTO> getDefaultNodes(String type) {
        List<GraphNodeDTO> nodes = new ArrayList<>();

        switch (type) {
            case "knowledge":
                nodes.add(createNode("node1", "变量", type));
                nodes.add(createNode("node2", "整数类型", type));
                nodes.add(createNode("node3", "循环", type));
                break;
            case "question":
                nodes.add(createNode("q1", "如何减小误差？", type));
                nodes.add(createNode("q2", "ε-δ定义太抽象", type));
                break;
            case "ability":
                nodes.add(createNode("a1", "基础语法", type));
                nodes.add(createNode("a2", "调试能力", type));
                break;
        }

        return nodes;
    }

    private GraphNodeDTO createNode(String id, String name, String type) {
        GraphNodeDTO node = new GraphNodeDTO();
        node.setId(id);
        node.setName(name);
        node.setLabel(name);
        node.setType(type);
        node.setX((int) (Math.random() * 800));
        node.setY((int) (Math.random() * 600));
        node.setProgress(Math.random() * 100);
        return node;
    }

    private List<GraphEdgeDTO> getDefaultEdges() {
        List<GraphEdgeDTO> edges = new ArrayList<>();

        // 添加一些默认的连接
        GraphEdgeDTO edge1 = new GraphEdgeDTO();
        edge1.setFrom("node1");
        edge1.setTo("node2");
        edges.add(edge1);

        GraphEdgeDTO edge2 = new GraphEdgeDTO();
        edge2.setFrom("node2");
        edge2.setTo("node3");
        edges.add(edge2);

        return edges;
    }

    private String getKnowledgeNodeLabel(String nodeId) {
        // 根据节点ID返回相应的标签
        Map<String, String> labels = new HashMap<>();
        labels.put("v1", "变量");
        labels.put("dt1", "整数类型");
        labels.put("loop", "循环");
        labels.put("limit", "极限定义");
        labels.put("tree", "二叉树");

        return labels.getOrDefault(nodeId, "知识点节点");
    }

    private String getKnowledgeNodeDescription(String nodeId) {
        // 根据节点ID返回相应的描述
        Map<String, String> descriptions = new HashMap<>();
        descriptions.put("v1", "变量是存储数据的基本单元，可以在程序运行过程中改变其值");
        descriptions.put("dt1", "整数类型用于表示整数值，包括正整数、负整数和零");
        descriptions.put("loop", "循环结构用于重复执行特定的代码块，直到满足退出条件");
        descriptions.put("limit", "极限是微积分的基本概念，描述函数在某个点的趋近行为");
        descriptions.put("tree", "二叉树是每个节点最多有两个子节点的树结构");

        return descriptions.getOrDefault(nodeId, "这是一个重要的知识点节点");
    }
}