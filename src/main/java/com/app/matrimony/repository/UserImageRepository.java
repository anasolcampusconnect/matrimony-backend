package com.app.matrimony.repository;

import com.app.matrimony.entity.UserImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserImageRepository
        extends JpaRepository<UserImage, Long> {

    List<UserImage> findByUserId(Long userId);

    long countByUserId(Long userId);
}