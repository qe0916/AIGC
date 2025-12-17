package com.education.webui.repository;

import com.education.webui.entity.WebUIHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 历史记录数据访问接口
 */
public interface WebUIHistoryRepository extends JpaRepository<WebUIHistory, Long> {

    // 根据用户ID分页查询历史记录
    Page<WebUIHistory> findByUserIdAndStatusOrderByGenerateTimeDesc(Long userId, Integer status, Pageable pageable);

    // 根据用户ID和日期范围查询
    @Query("SELECT h FROM WebUIHistory h WHERE h.userId = :userId AND h.status = 1 " +
            "AND h.generateTime BETWEEN :startDate AND :endDate " +
            "ORDER BY h.generateTime DESC")
    Page<WebUIHistory> findByUserIdAndDateRange(
            @Param("userId") Long userId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            Pageable pageable);

    // 关键词搜索（在提示词中搜索）
    @Query("SELECT h FROM WebUIHistory h WHERE h.userId = :userId AND h.status = 1 " +
            "AND (h.promptText LIKE %:keyword% OR h.negativePrompt LIKE %:keyword%) " +
            "ORDER BY h.generateTime DESC")
    Page<WebUIHistory> searchByKeyword(
            @Param("userId") Long userId,
            @Param("keyword") String keyword,
            Pageable pageable);

    // 查询用户的收藏历史
    List<WebUIHistory> findByUserIdAndIsCollectedAndStatus(Long userId, Integer isCollected, Integer status);

    // 更新收藏状态
    @Modifying
    @Transactional
    @Query("UPDATE WebUIHistory h SET h.isCollected = :isCollected WHERE h.id = :id")
    int updateCollectStatus(@Param("id") Long id, @Param("isCollected") Integer isCollected);

    // 根据ID和用户ID查询（确保用户只能操作自己的数据）
    @Query("SELECT h FROM WebUIHistory h WHERE h.id = :id AND h.userId = :userId")
    WebUIHistory findByIdAndUserId(@Param("id") Long id, @Param("userId") Long userId);
}
