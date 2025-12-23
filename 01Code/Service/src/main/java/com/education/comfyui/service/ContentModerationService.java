package com.comfyui.service;

import com.comfyui.entity.PromptFilter;
import com.comfyui.repository.PromptFilterRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 内容审核服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ContentModerationService {

    private final PromptFilterRepository filterRepository;

    // 内置NSFW关键词
    private static final List<String> NSFW_KEYWORDS = List.of(
            "nsfw", "nude", "naked", "sex", "porn", "xxx",
            "explicit", "adult only", "hentai", "erotic"
    );

    /**
     * 检查prompt是否合规
     */
    public boolean checkPrompt(Map<String, Object> prompt) {
        List<String> textsToCheck = extractTexts(prompt);
        
        for (String text : textsToCheck) {
            // 快速检查内置关键词
            if (containsNSFW(text)) {
                log.warn("检测到NSFW内容: {}", text.substring(0, Math.min(50, text.length())));
                return false;
            }
            
            // 检查数据库中的过滤规则
            List<PromptFilter> filters = filterRepository.findByIsActiveTrue();
            for (PromptFilter filter : filters) {
                if (text.toLowerCase().contains(filter.getKeyword().toLowerCase())) {
                    log.warn("检测到违规内容: {} (规则: {})", text.substring(0, Math.min(50, text.length())), filter.getKeyword());
                    return false;
                }
            }
        }
        
        return true;
    }

    /**
     * 从prompt中提取所有文本
     */
    @SuppressWarnings("unchecked")
    private List<String> extractTexts(Map<String, Object> prompt) {
        List<String> texts = new ArrayList<>();
        
        for (Object value : prompt.values()) {
            if (value instanceof Map) {
                Map<String, Object> nodeData = (Map<String, Object>) value;
                Object inputs = nodeData.get("inputs");
                if (inputs instanceof Map) {
                    Map<String, Object> inputsMap = (Map<String, Object>) inputs;
                    for (Object inputValue : inputsMap.values()) {
                        if (inputValue instanceof String && !((String) inputValue).isEmpty()) {
                            texts.add((String) inputValue);
                        }
                    }
                }
            }
        }
        
        return texts;
    }

    /**
     * 快速检查NSFW关键词
     */
    private boolean containsNSFW(String text) {
        String lowerText = text.toLowerCase();
        return NSFW_KEYWORDS.stream().anyMatch(lowerText::contains);
    }

    /**
     * 检查图片（预留接口）
     */
    public boolean checkImage(byte[] imageData) {
        // TODO: 接入第三方图片审核API
        return true;
    }
}
