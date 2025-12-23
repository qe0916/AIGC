package com.comfyui.repository;

import com.comfyui.entity.Artwork;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
    
    Optional<Artwork> findByArtworkId(String artworkId);
    
    Page<Artwork> findByUserIdAndIsDeletedFalseOrderByCreatedAtDesc(Long userId, Pageable pageable);
    
    Page<Artwork> findByIsPublicTrueAndIsDeletedFalseOrderByCreatedAtDesc(Pageable pageable);
}
