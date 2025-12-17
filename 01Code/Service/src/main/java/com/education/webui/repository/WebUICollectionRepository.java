package com.education.webui.repository;

import com.education.webui.entity.WebUICollection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * 收藏关系数据访问接口
 */
public interface WebUICollectionRepository extends JpaRepository<WebUICollection, Long> {

    // 根据用户ID查询收藏记录
    Page<WebUICollection> findByUserIdOrderByCollectTimeDesc(Long userId, Pageable pageable);

    // 查询用户是否已收藏某个作品
    @Query("SELECT c FROM WebUICollection c WHERE " +
            "(c.userId = :userId AND c.inspirationId = :targetId AND c.collectType = 1) OR " +
            "(c.userId = :userId AND c.historyId = :targetId AND c.collectType = 2)")
    Optional<WebUICollection> findUserCollection(
            @Param("userId") Long userId,
            @Param("targetId") Long targetId);

    // 删除收藏
    @Modifying
    @Transactional
    @Query("DELETE FROM WebUICollection c WHERE " +
            "(c.userId = :userId AND c.inspirationId = :targetId AND c.collectType = 1) OR " +
            "(c.userId = :userId AND c.historyId = :targetId AND c.collectType = 2)")
    int deleteUserCollection(
            @Param("userId") Long userId,
            @Param("targetId") Long targetId);

    // 查询用户的灵感作品收藏
    @Query("SELECT c FROM WebUICollection c WHERE c.userId = :userId AND c.collectType = 1")
    List<WebUICollection> findInspirationCollectionsByUserId(@Param("userId") Long userId);

    // 查询用户的历史记录收藏
    @Query("SELECT c FROM WebUICollection c WHERE c.userId = :userId AND c.collectType = 2")
    List<WebUICollection> findHistoryCollectionsByUserId(@Param("userId") Long userId);

    // 检查是否已收藏某个灵感作品
    boolean existsByUserIdAndInspirationId(Long userId, Long inspirationId);

    // 检查是否已收藏某个历史记录
    boolean existsByUserIdAndHistoryId(Long userId, Long historyId);
}