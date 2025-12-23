package com.comfyui.controller;

import com.comfyui.dto.Result;
import com.comfyui.entity.Artwork;
import com.comfyui.repository.ArtworkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/artworks")
@RequiredArgsConstructor
public class ArtworkController {

    private final ArtworkRepository artworkRepository;

    /**
     * 获取用户作品列表
     */
    @GetMapping("/my")
    public Result<?> getMyArtworks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            Authentication authentication) {
        try {
            Long userId = (Long) authentication.getPrincipal();
            Page<Artwork> artworks = artworkRepository
                    .findByUserIdAndIsDeletedFalseOrderByCreatedAtDesc(userId, PageRequest.of(page, size));

            return Result.success(Map.of(
                    "artworks", artworks.getContent(),
                    "pagination", Map.of(
                            "page", page,
                            "size", size,
                            "total", artworks.getTotalElements()
                    )
            ));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取公开作品（画廊）
     */
    @GetMapping("/gallery")
    public Result<?> getGallery(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {
        Page<Artwork> artworks = artworkRepository
                .findByIsPublicTrueAndIsDeletedFalseOrderByCreatedAtDesc(PageRequest.of(page, size));

        return Result.success(Map.of(
                "artworks", artworks.getContent(),
                "pagination", Map.of(
                        "page", page,
                        "size", size,
                        "total", artworks.getTotalElements()
                )
        ));
    }

    /**
     * 获取作品详情
     */
    @GetMapping("/{artworkId}")
    public Result<Artwork> getArtwork(@PathVariable String artworkId) {
        Artwork artwork = artworkRepository.findByArtworkId(artworkId)
                .orElse(null);
        if (artwork == null) {
            return Result.error("作品不存在");
        }
        return Result.success(artwork);
    }

    /**
     * 设置作品公开状态
     */
    @PatchMapping("/{artworkId}/visibility")
    public Result<?> setVisibility(
            @PathVariable String artworkId,
            @RequestBody Map<String, Boolean> body,
            Authentication authentication) {
        try {
            Long userId = (Long) authentication.getPrincipal();
            Artwork artwork = artworkRepository.findByArtworkId(artworkId)
                    .orElseThrow(() -> new RuntimeException("作品不存在"));

            if (!artwork.getUserId().equals(userId)) {
                return Result.error("无权操作此作品");
            }

            artwork.setIsPublic(body.getOrDefault("isPublic", false));
            artworkRepository.save(artwork);

            return Result.success(artwork.getIsPublic() ? "作品已公开" : "作品已设为私密", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 删除作品
     */
    @DeleteMapping("/{artworkId}")
    public Result<?> deleteArtwork(
            @PathVariable String artworkId,
            Authentication authentication) {
        try {
            Long userId = (Long) authentication.getPrincipal();
            Artwork artwork = artworkRepository.findByArtworkId(artworkId)
                    .orElseThrow(() -> new RuntimeException("作品不存在"));

            if (!artwork.getUserId().equals(userId)) {
                return Result.error("无权删除此作品");
            }

            artwork.setIsDeleted(true);
            artworkRepository.save(artwork);

            return Result.success("作品已删除", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
