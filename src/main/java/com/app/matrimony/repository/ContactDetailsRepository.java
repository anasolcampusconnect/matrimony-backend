package com.app.matrimony.repository;

import com.app.matrimony.entity.ContactDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContactDetailsRepository extends JpaRepository<ContactDetails, Long> {

    ContactDetails findByUserId(Long userId);
    Optional<ContactDetails> findByUserProfileId(String profileId);
}
