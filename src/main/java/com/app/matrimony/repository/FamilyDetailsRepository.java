package com.app.matrimony.repository;

import com.app.matrimony.entity.FamilyDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FamilyDetailsRepository extends JpaRepository<FamilyDetails,Long> {
    Optional<FamilyDetails> findById(Long id);
    FamilyDetails findByUserId(Long userId);
    Optional<FamilyDetails> findByUserProfileId(String profileId);
}
