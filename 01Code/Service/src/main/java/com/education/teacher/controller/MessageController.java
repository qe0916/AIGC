package com.education.teacher.controller;

import com.education.teacher.service.MessageService;
import com.education.teacher.vo.MessageVO;
import com.education.teacher.vo.PageVO;
import com.education.teacher.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher/message")
@RequiredArgsConstructor
@Tag(name = "教师消息中心", description = "教师消息相关接口")
public class MessageController {

    private final MessageService messageService;

    // 获取消息列表（分页）
    @GetMapping("/list")
    @Operation(summary = "获取消息列表")
    public Result<PageVO<MessageVO>> getMessages(
            @Parameter(description = "教师ID", required = true) @RequestParam Long teacherId,
            @Parameter(description = "消息类型(all/system/task/interact/unread)") @RequestParam(required = false, defaultValue = "all") String type,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页条数") @RequestParam(defaultValue = "10") int size) {
        return messageService.getMessages(teacherId, type, page, size);
    }

    // 标记消息为已读
    @PostMapping("/read")
    @Operation(summary = "标记消息为已读")
    public Result<Void> markAsRead(
            @Parameter(description = "教师ID", required = true) @RequestParam Long teacherId,
            @Parameter(description = "消息ID列表", required = true) @RequestBody List<Long> msgIds) {
        return messageService.markAsRead(teacherId, msgIds);
    }

    // 全部消息标为已读
    @PostMapping("/read/all")
    @Operation(summary = "全部消息标为已读")
    public Result<Void> markAllRead(
            @Parameter(description = "教师ID", required = true) @RequestParam Long teacherId) {
        return messageService.markAllRead(teacherId);
    }

    // 删除消息（修复语法错误的核心部分）
    @DeleteMapping("/{msgId}")
    @Operation(summary = "删除消息") // 补充缺失的注解
    public Result<Void> deleteMessage( // 补充返回值和方法名（标识符）
                                       @Parameter(description = "消息ID", required = true) @PathVariable Long msgId, // 补全参数注解
                                       @Parameter(description = "教师ID", required = true) @RequestParam Long teacherId) {
        return messageService.deleteMessage(teacherId, msgId);
    }
}