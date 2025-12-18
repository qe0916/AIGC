package com.education.teacher.controller;

import com.education.teacher.service.TeacherCollectionService;
import com.education.teacher.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 教师收藏夹控制器
 * <p>
 * 统一资源管理中心。支持对平台上的多种资源（课程、创作、模型、数据集）进行收藏。
 * 支持用户创建自定义收藏夹进行分类管理。
 * </p>
 */
@RestController
@RequestMapping("/teacher/collection")
@RequiredArgsConstructor
@Tag(name = "07. 我的收藏夹", description = "管理收藏的课程、资源及自定义收藏夹分类")
public class TeacherCollectionController {

    private final TeacherCollectionService collectionService;

    /**
     * 获取收藏列表
     * <p>
     * 根据资源类型 (ResourceType) 聚合查询收藏内容。
     * 这是一个多态接口，根据 type 不同，返回的 List 内部对象结构可能不同。
     * </p>
     *
     * @param teacherId 教师ID
     * @param type 资源类型: course(课程), work(作品), model(模型)
     * @return 泛型资源列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取收藏列表", description = "按类型筛选收藏内容，支持多态返回")
    public Result<List<Object>> list(
            @Parameter(description = "教师ID") @RequestParam Long teacherId,
            @Parameter(description = "类型: course/work") @RequestParam String type) {
        return collectionService.getCollectionList(teacherId, type);
    }

    /**
     * 新建收藏夹
     * <p>
     * 创建一个新的自定义收藏夹目录，用于整理零散的收藏资源。
     * </p>
     *
     * @param folderName 收藏夹名称（限制 20 字以内）
     * @return 创建结果
     */
    @PostMapping("/folder/add")
    @Operation(summary = "新建收藏夹", description = "创建自定义分类收藏夹")
    public Result<Void> createFolder(
            @Parameter(description = "收藏夹名称") @RequestParam String folderName) {
        return collectionService.createFolder(folderName);
    }
}