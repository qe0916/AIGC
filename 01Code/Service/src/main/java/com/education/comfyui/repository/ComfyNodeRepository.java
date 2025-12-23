package com.comfyui.repository;

import com.comfyui.entity.ComfyNode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ComfyNodeRepository extends JpaRepository<ComfyNode, Long> {
    
    Optional<ComfyNode> findByName(String name);
    
    List<ComfyNode> findByIsEnabledTrueOrderByCategoryAscNameAsc();
    
    List<ComfyNode> findByCategoryAndIsEnabledTrue(String category);
    
    List<String> findDistinctCategoryByIsEnabledTrue();
}
