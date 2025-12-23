package com.education.controller;

// 确保这个导入语句存在
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.education.service.ModelService;
import com.education.vo.ResultVO;
import com.education.vo.ModelVO;
import com.education.vo.ModelDetailVO;
import java.util.List;

@RestController
@RequestMapping("/api/models")
@CrossOrigin(origins = "*")
@Tag(name = "模型管理", description = "AI模型相关接口")
public class ModelController {

    @Autowired
    private ModelService modelService;

    @GetMapping
    @Operation(summary = "获取模型列表")
    public ResultVO<List<ModelVO>> getModelList(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String tags,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        return new ResultVO<>(200, "成功", null);
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取模型详情")
    public ResultVO<ModelDetailVO> getModelDetail(@PathVariable Long id) {
        return new ResultVO<>(200, "成功", null);
    }

    @PostMapping("/{id}/download")
    @Operation(summary = "下载模型")
    public ResultVO<String> downloadModel(@PathVariable Long id) {
        return new ResultVO<>(200, "成功", "download_url");
    }
}