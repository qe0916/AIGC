package com.education.webui.controller;

import com.education.webui.dto.*;
import com.education.webui.entity.WebUIHistory;
import com.education.webui.entity.WebUIInspiration;
import com.education.webui.entity.WebUICollection;
import com.education.webui.service.WebUIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.fasterxml.jackson.core.JsonProcessingException;

import jakarta.validation.Valid;
import java.util.List;

/**
 * WebUI 接口控制器
 * 提供所有前端调用的 API
 */
@RestController
@RequestMapping("/api/webui")
@Validated
public class WebUIController {

    @Autowired
    private WebUIService webUIService;

    /**
     * 1. 保存生成记录（文生图/图生图）
     * POST /api/webui/save-record
     */
    @PostMapping("/save-record")
    public ResponseEntity<ApiResponse<WebUIHistory>> saveGenerationRecord(
            @Valid @RequestBody WebUIRequestDTO requestDTO,
            @RequestParam String imageUrl) throws JsonProcessingException {

        WebUIHistory history = webUIService.saveGenerationRecord(requestDTO, imageUrl);
        return ResponseEntity.ok(ApiResponse.success(history));
    }

    /**
     * 2. 获取历史记录列表
     * GET /api/webui/history
     */
    @GetMapping("/history")
    public ResponseEntity<ApiResponse<List<WebUIHistory>>> getHistory(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {

        Page<WebUIHistory> historyPage = webUIService.getUserHistory(userId, page, size);
        return ResponseEntity.ok(ApiResponse.success(
                historyPage.getContent(),
                historyPage.getTotalElements(),
                historyPage.getTotalPages()
        ));
    }

    /**
     * 3. 获取历史记录详情
     * GET /api/webui/history/{id}
     */
    @GetMapping("/history/{id}")
    public ResponseEntity<ApiResponse<WebUIHistory>> getHistoryDetail(
            @PathVariable Long id,
            @RequestParam Long userId) {

        WebUIHistory history = webUIService.getHistoryDetail(id, userId);
        if (history != null) {
            return ResponseEntity.ok(ApiResponse.success(history));
        } else {
            return ResponseEntity.ok(ApiResponse.error("历史记录不存在"));
        }
    }

    /**
     * 4. 日期筛选历史记录
     * GET /api/webui/history/by-date
     */
    @GetMapping("/history/by-date")
    public ResponseEntity<ApiResponse<List<WebUIHistory>>> getHistoryByDateRange(
            @RequestParam Long userId,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {

        Page<WebUIHistory> historyPage = webUIService.getHistoryByDateRange(
                userId,
                java.time.LocalDate.parse(startDate),
                java.time.LocalDate.parse(endDate),
                page,
                size);

        return ResponseEntity.ok(ApiResponse.success(
                historyPage.getContent(),
                historyPage.getTotalElements(),
                0
        ));
    }

    /**
     * 5. 关键词搜索历史记录
     * GET /api/webui/history/search
     */
    @GetMapping("/history/search")
    public ResponseEntity<ApiResponse<List<WebUIHistory>>> searchHistory(
            @RequestParam Long userId,
            @RequestParam String keyword,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {

        Page<WebUIHistory> historyPage = webUIService.searchHistory(userId, keyword, page, size);
        return ResponseEntity.ok(ApiResponse.success(
                historyPage.getContent(),
                historyPage.getTotalElements(),
                0
        ));
    }

    /**
     * 6. 创建灵感作品
     * POST /api/webui/inspiration
     */
    @PostMapping("/inspiration")
    public ResponseEntity<ApiResponse<WebUIInspiration>> createInspiration(
            @Valid @RequestBody WebUIInspirationDTO dto) {

        WebUIInspiration inspiration = webUIService.createInspiration(dto);
        return ResponseEntity.ok(ApiResponse.success(inspiration));
    }

    /**
     * 7. 获取灵感库作品列表
     * GET /api/webui/inspirations
     */
    @GetMapping("/inspirations")
    public ResponseEntity<ApiResponse<List<WebUIInspiration>>> getInspirations(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "12") Integer size) {

        Page<WebUIInspiration> inspirationPage = webUIService.getInspirations(page, size);
        return ResponseEntity.ok(ApiResponse.success(
                inspirationPage.getContent(),
                inspirationPage.getTotalElements(),
                inspirationPage.getTotalPages()
        ));
    }

    /**
     * 8. 搜索灵感作品
     * GET /api/webui/inspirations/search
     */
    @GetMapping("/inspirations/search")
    public ResponseEntity<ApiResponse<List<WebUIInspiration>>> searchInspirations(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "12") Integer size) {

        Page<WebUIInspiration> inspirationPage = webUIService.searchInspirations(keyword, page, size);
        return ResponseEntity.ok(ApiResponse.success(
                inspirationPage.getContent(),
                inspirationPage.getTotalElements(),
                inspirationPage.getTotalPages()
        ));
    }

    /**
     * 9. 收藏作品
     * POST /api/webui/collect
     */
    @PostMapping("/collect")
    public ResponseEntity<ApiResponse<Boolean>> collectItem(
            @Valid @RequestBody CollectionRequestDTO dto) {

        boolean success = webUIService.collectItem(dto);
        if (success) {
            return ResponseEntity.ok(ApiResponse.success(true));
        } else {
            return ResponseEntity.ok(ApiResponse.error("已收藏，请勿重复操作"));
        }
    }

    /**
     * 10. 取消收藏
     * DELETE /api/webui/collect
     */
    @DeleteMapping("/collect")
    public ResponseEntity<ApiResponse<Boolean>> cancelCollect(
            @RequestParam Long userId,
            @RequestParam Long targetId) {

        boolean success = webUIService.cancelCollect(userId, targetId);
        if (success) {
            return ResponseEntity.ok(ApiResponse.success(true));
        } else {
            return ResponseEntity.ok(ApiResponse.error("未找到收藏记录"));
        }
    }

    /**
     * 11. 获取用户收藏列表
     * GET /api/webui/collections
     */
    @GetMapping("/collections")
    public ResponseEntity<ApiResponse<List<WebUICollection>>> getUserCollections(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {

        Page<WebUICollection> collectionPage = webUIService.getUserCollections(userId, page, size);
        return ResponseEntity.ok(ApiResponse.success(
                collectionPage.getContent(),
                collectionPage.getTotalElements(),
                collectionPage.getTotalPages()
        ));
    }

    /**
     * 12. 检查是否已收藏
     * GET /api/webui/check-collect
     */
    @GetMapping("/check-collect")
    public ResponseEntity<ApiResponse<Boolean>> checkIfCollected(
            @RequestParam Long userId,
            @RequestParam Long targetId) {

        boolean isCollected = webUIService.checkIfCollected(userId, targetId);
        return ResponseEntity.ok(ApiResponse.success(isCollected));
    }

    /**
     * 13. 删除历史记录
     * DELETE /api/webui/history/{id}
     */
    @DeleteMapping("/history/{id}")
    public ResponseEntity<ApiResponse<Boolean>> deleteHistory(
            @PathVariable Long id,
            @RequestParam Long userId) {

        boolean success = webUIService.deleteHistory(id, userId);
        if (success) {
            return ResponseEntity.ok(ApiResponse.success(true));
        } else {
            return ResponseEntity.ok(ApiResponse.error("删除失败，记录不存在或无权限"));
        }
    }

    /**
     * 全局异常处理
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handleException(Exception e) {
        return ResponseEntity.status(500)
                .body(ApiResponse.error("服务器内部错误: " + e.getMessage()));
    }
}
