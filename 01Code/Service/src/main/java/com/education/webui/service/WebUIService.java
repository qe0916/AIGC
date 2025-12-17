package com.education.webui.service;

import com.education.webui.dto.WebUIRequestDTO;
import com.education.webui.dto.WebUIInspirationDTO;
import com.education.webui.dto.CollectionRequestDTO;
import com.education.webui.entity.WebUIHistory;
import com.education.webui.entity.WebUIInspiration;
import com.education.webui.entity.WebUICollection;
import com.education.webui.repository.WebUIHistoryRepository;
import com.education.webui.repository.WebUIInspirationRepository;
import com.education.webui.repository.WebUICollectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * WebUI 业务逻辑处理类
 */
@Service
public class WebUIService {

    @Autowired
    private WebUIHistoryRepository historyRepository;

    @Autowired
    private WebUIInspirationRepository inspirationRepository;

    @Autowired
    private WebUICollectionRepository collectionRepository;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * 保存生成记录
     */
    @Transactional
    public WebUIHistory saveGenerationRecord(WebUIRequestDTO requestDTO, String imageUrl) throws JsonProcessingException {
        WebUIHistory history = new WebUIHistory();
        history.setUserId(requestDTO.getUserId());
        history.setSessionId(requestDTO.getSessionId());
        history.setPromptText(requestDTO.getPromptText());
        history.setNegativePrompt(requestDTO.getNegativePrompt());
        history.setImageUrl(imageUrl);
        history.setGenerateType(requestDTO.getGenerateType());
        history.setGenerateTime(LocalDateTime.now());

        // 保存参数为JSON
        Map<String, Object> params = new HashMap<>();
        params.put("modelName", requestDTO.getModelName());
        params.put("steps", requestDTO.getSteps());
        params.put("cfgScale", requestDTO.getCfgScale());
        params.put("seed", requestDTO.getSeed());
        params.put("samplerName", requestDTO.getSamplerName());
        params.put("width", requestDTO.getWidth());
        params.put("height", requestDTO.getHeight());

        // 转换为JSON字符串
        history.setParamsJson(objectMapper.writeValueAsString(params));

        return historyRepository.save(history);
    }

    /**
     * 获取用户历史记录（分页）
     */
    public Page<WebUIHistory> getUserHistory(Long userId, Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        return historyRepository.findByUserIdAndStatusOrderByGenerateTimeDesc(userId, 1, pageable);
    }

    /**
     * 根据日期筛选历史记录
     */
    public Page<WebUIHistory> getHistoryByDateRange(Long userId, LocalDate startDate, LocalDate endDate, Integer page, Integer size) {
        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(LocalTime.MAX);
        Pageable pageable = PageRequest.of(page - 1, size);

        return historyRepository.findByUserIdAndDateRange(userId, startDateTime, endDateTime, pageable);
    }

    /**
     * 关键词搜索历史记录
     */
    public Page<WebUIHistory> searchHistory(Long userId, String keyword, Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        return historyRepository.searchByKeyword(userId, keyword, pageable);
    }

    /**
     * 创建灵感作品
     */
    @Transactional
    public WebUIInspiration createInspiration(WebUIInspirationDTO dto) {
        WebUIInspiration inspiration = new WebUIInspiration();
        inspiration.setUserId(dto.getUserId());
        inspiration.setTitle(dto.getTitle());
        inspiration.setPromptText(dto.getPromptText());
        inspiration.setNegativePrompt(dto.getNegativePrompt());
        inspiration.setImageUrl(dto.getImageUrl());
        inspiration.setModelName(dto.getModelName());
        inspiration.setSamplerName(dto.getSamplerName());
        inspiration.setStyleTags(dto.getStyleTags());
        inspiration.setIsPublic(dto.getIsPublic());
        inspiration.setCreateTime(LocalDateTime.now());
        inspiration.setUpdateTime(LocalDateTime.now());

        return inspirationRepository.save(inspiration);
    }

    /**
     * 获取灵感库作品（分页）
     */
    public Page<WebUIInspiration> getInspirations(Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        return inspirationRepository.findByIsPublicAndStatusOrderByCreateTimeDesc(1, 1, pageable);
    }

    /**
     * 搜索灵感作品
     */
    public Page<WebUIInspiration> searchInspirations(String keyword, Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        return inspirationRepository.searchByKeyword(keyword, pageable);
    }

    /**
     * 收藏作品
     */
    @Transactional
    public boolean collectItem(CollectionRequestDTO dto) {
        // 检查是否已收藏
        Optional<WebUICollection> existing = collectionRepository.findUserCollection(dto.getUserId(), dto.getTargetId());
        if (existing.isPresent()) {
            return false; // 已收藏
        }

        WebUICollection collection = new WebUICollection();
        collection.setUserId(dto.getUserId());
        collection.setCollectType(dto.getCollectType());
        collection.setCollectTime(LocalDateTime.now());

        if (dto.getCollectType() == 1) {
            collection.setInspirationId(dto.getTargetId());
            // 增加收藏计数
            Optional<WebUIInspiration> inspiration = inspirationRepository.findById(dto.getTargetId());
            inspiration.ifPresent(i -> {
                i.setCollectCount(i.getCollectCount() + 1);
                inspirationRepository.save(i);
            });
        } else if (dto.getCollectType() == 2) {
            collection.setHistoryId(dto.getTargetId());
            // 更新历史记录的收藏状态
            historyRepository.updateCollectStatus(dto.getTargetId(), 1);
        }

        collectionRepository.save(collection);
        return true;
    }

    /**
     * 取消收藏
     */
    @Transactional
    public boolean cancelCollect(Long userId, Long targetId) {
        // 检查是否存在收藏记录
        Optional<WebUICollection> existing = collectionRepository.findUserCollection(userId, targetId);
        if (!existing.isPresent()) {
            return false; // 未收藏
        }

        WebUICollection collection = existing.get();

        // 减少收藏计数（如果是灵感作品）
        if (collection.getCollectType() == 1 && collection.getInspirationId() != null) {
            Optional<WebUIInspiration> inspiration = inspirationRepository.findById(collection.getInspirationId());
            inspiration.ifPresent(i -> {
                i.setCollectCount(Math.max(0, i.getCollectCount() - 1));
                inspirationRepository.save(i);
            });
        }
        // 更新历史记录状态（如果是历史记录）
        else if (collection.getCollectType() == 2 && collection.getHistoryId() != null) {
            historyRepository.updateCollectStatus(collection.getHistoryId(), 0);
        }

        // 删除收藏记录
        collectionRepository.deleteUserCollection(userId, targetId);
        return true;
    }

    /**
     * 获取用户收藏列表
     */
    public Page<WebUICollection> getUserCollections(Long userId, Integer page, Integer size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        return collectionRepository.findByUserIdOrderByCollectTimeDesc(userId, pageable);
    }

    /**
     * 检查用户是否已收藏某个作品
     */
    public boolean checkIfCollected(Long userId, Long targetId) {
        return collectionRepository.findUserCollection(userId, targetId).isPresent();
    }

    /**
     * 获取单个历史记录详情
     */
    public WebUIHistory getHistoryDetail(Long id, Long userId) {
        return historyRepository.findByIdAndUserId(id, userId);
    }

    /**
     * 删除历史记录（软删除）
     */
    @Transactional
    public boolean deleteHistory(Long id, Long userId) {
        WebUIHistory history = historyRepository.findByIdAndUserId(id, userId);
        if (history != null) {
            history.setStatus(0);
            historyRepository.save(history);
            return true;
        }
        return false;
    }
}
