package com.education.controller;  // 添加包声明

import com.education.service.WorkService;
import com.education.vo.CommentVO;
import com.education.vo.ResultVO;
import com.education.vo.WorkVO;
import com.education.dto.CommentDTO;
import com.education.common.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/works")
@CrossOrigin(origins = "*")
@Tag(name = "作品管理", description = "AI作品相关接口")
public class WorkController {

    @Autowired
    private WorkService workService;

    @GetMapping("/{id}")
    @Operation(summary = "获取作品详情")
    public Object getWorkDetail(@PathVariable Long id) {  // 临时改为Object
        WorkVO work = workService.getWorkDetail(id);
        return new ResultVO<>(200, "成功", work);
    }

    @PostMapping("/{id}/like")
    @Operation(summary = "点赞作品")
    public Object likeWork(@PathVariable Long id) {  // 临时改为Object
        Boolean result = workService.likeWork(id);
        return new ResultVO<>(200, "成功", result);
    }

    @PostMapping("/{id}/collect")
    @Operation(summary = "收藏作品")
    public Object collectWork(@PathVariable Long id) {  // 临时改为Object
        Boolean result = workService.collectWork(id);
        return new ResultVO<>(200, "成功", result);
    }

    @PostMapping("/{id}/comment")
    @Operation(summary = "评论作品")
    public Object commentWork(@PathVariable Long id, @Valid @RequestBody CommentDTO commentDTO) {
        Boolean result = workService.commentWork(id, commentDTO);
        return new ResultVO<>(200, "成功", result);
    }

    @GetMapping("/{id}/comments")
    @Operation(summary = "获取作品评论列表")
    public Object getWorkComments(  // 临时改为Object
                                    @PathVariable Long id,
                                    @RequestParam(defaultValue = "1") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size) {
        PageResult<CommentVO> result = workService.getWorkComments(id, page, size);
        return new ResultVO<>(200, "成功", result);
    }
}