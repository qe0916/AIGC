package com.comfyui.repository;

import com.comfyui.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    Optional<Task> findByTaskId(String taskId);
    
    Page<Task> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);
    
    long countByStatus(Task.TaskStatus status);
}
