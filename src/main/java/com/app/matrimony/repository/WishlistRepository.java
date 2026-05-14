package com.app.matrimony.repository;

import com.app.matrimony.entity.Wishlist;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WishlistRepository extends JpaRepository<Wishlist,Long> {
    boolean existsByUserIdAndTargetUserId(Long userId,Long targetUserId);
    Page<Wishlist> findAll(Pageable pageable);
    Optional<Wishlist> findById(Long id);
}
