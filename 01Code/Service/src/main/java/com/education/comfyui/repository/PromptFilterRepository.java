package com.comfyui.repository;

import com.comfyui.entity.PromptFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PromptFilterRepository extends JpaRepository<PromptFilter, Long> {
    
    List<PromptFilter> findByIsActiveTrue();
}
