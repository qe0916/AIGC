package com.education.teacher.controller;

import com.education.teacher.service.TeacherCreationService;
import com.education.teacher.vo.CreationVO;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 教师创作中心控制器
 * <p>
 * 全平台 AIGC 资产的核心管理入口。
 * 负责处理图片、视频、模型、工作流等多种类型的数字资产。
 * 包含资产的上传、元数据提取 (Remix)、以及发布前的合规性检查。
 * </p>
 */
@RestController
@RequestMapping("/teacher/creation")
@RequiredArgsConstructor
@Tag(name = "04. 创作中心", description = "管理 AIGC 创作资产、参数反推及发布审核")
public class TeacherCreationController {

    private final TeacherCreationService creationService;

    /**
     * 获取创作列表
     * <p>
     * 支持多维度筛选：
     * 1. 根据 type 筛选图片/视频/模型。
     * 2. 默认只展示未删除 (is_deleted=0) 的资产。
     * </p>
     *
     * @param teacherId 教师ID
     * @param type 资产类型 (image/video/model/workflow)
     * @param page 页码
     * @param size 每页条数
     * @return 创作资产列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取创作列表")
    public Result<PageVO<CreationVO>> list(
            @Parameter(description = "教师ID") @RequestParam Long teacherId,
            @Parameter(description = "类型(image/video/model)") @RequestParam(required = false) String type,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return creationService.getCreationList(teacherId, type, page, size);
    }

    /**
     * 解析一键同款参数 (Remix)
     * <p>
     * 深度解析 AIGC 图片的元数据 (Metadata/Exif)。
     * 提取生成该图片所使用的 Prompt (提示词)、Seed (种子)、Sampler (采样器) 及 Model Hash。
     * 用于前端“一键同款”功能的回填。
     * </p>
     *
     * @param creationId 创作ID
     * @return 包含所有生成参数的 Map 集合
     */
    @GetMapping("/remix")
    @Operation(summary = "解析一键同款参数", description = "从作品元数据中提取 Prompt 和 Seed，用于复刻创作")
    public Result<Map<String, String>> remix(
            @Parameter(description = "创作ID") @RequestParam Long creationId) {
        return creationService.parseRemixParams(creationId);
    }

    /**
     * 发布作品
     * <p>
     * 将“私有”状态的创作资产更改为“审核中”。
     * 触发内容安全审核流程 (Content Security Audit)，检测是否包含违规敏感信息。
     * </p>
     *
     * @param params 包含 creationId 的请求体
     * @return 提交结果提示
     */
    @PostMapping("/publish")
    @Operation(summary = "发布作品")
    public Result<String> publish(@RequestBody Map<String, Long> params) {
        return creationService.publishCreation(params.get("creationId"));
    }
}