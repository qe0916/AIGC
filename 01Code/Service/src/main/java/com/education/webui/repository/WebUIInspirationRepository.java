package com.education.webui.repository;

import com.education.webui.entity.WebUIInspiration;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

/**
 * 灵感作品数据访问接口
 */
public interface WebUIInspirationRepository extends JpaRepository<WebUIInspiration, Long> {

    // 分页查询公开的灵感作品
    Page<WebUIInspiration> findByIsPublicAndStatusOrderByCreateTimeDesc(Integer isPublic, Integer status, Pageable pageable);

    // 根据用户ID查询
    Page<WebUIInspiration> findByUserIdAndStatusOrderByCreateTimeDesc(Long userId, Integer status, Pageable pageable);

    // 关键词搜索（标题或提示词）
    @Query("SELECT i FROM WebUIInspiration i WHERE i.isPublic = 1 AND i.status = 1 " +
            "AND (i.title LIKE %:keyword% OR i.promptText LIKE %:keyword% OR i.styleTags LIKE %:keyword%) " +
            "ORDER BY i.createTime DESC")
    Page<WebUIInspiration> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    // 根据风格标签搜索
    Page<WebUIInspiration> findByStyleTagsContainingAndIsPublicAndStatus(String styleTags, Integer isPublic, Integer status, Pageable pageable);

    // 查询热门作品（按收藏数排序）
    Page<WebUIInspiration> findByIsPublicAndStatusOrderByCollectCountDesc(Integer isPublic, Integer status, Pageable pageable);

    // 根据ID查询（仅公开作品）
    @Query("SELECT i FROM WebUIInspiration i WHERE i.id = :id AND i.isPublic = 1 AND i.status = 1")
    WebUIInspiration findPublicById(@Param("id") Long id);
}