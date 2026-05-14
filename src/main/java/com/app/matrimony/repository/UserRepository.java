package com.app.matrimony.repository;

import com.app.matrimony.entity.Gender;
import com.app.matrimony.entity.MatrimonyUser;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface UserRepository
        extends JpaRepository<MatrimonyUser, Long>, JpaSpecificationExecutor<MatrimonyUser> {

    boolean existsByPhoneNumber(String phoneNumber);

    boolean existsByEmail(String email);
    Optional<MatrimonyUser> findByPhoneNumber(String phoneNumber);
    Optional<MatrimonyUser> findByProfileId(String profileId);
    Page<MatrimonyUser> findByGender(
            Gender gender,
            Pageable pageable
    );
    Page<MatrimonyUser> findAll(Pageable pageable);
}