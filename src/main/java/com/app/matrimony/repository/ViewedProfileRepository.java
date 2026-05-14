package com.app.matrimony.repository;

import com.app.matrimony.entity.ViewedProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ViewedProfileRepository extends JpaRepository<ViewedProfile, Long> {

    Optional<ViewedProfile> findByViewerIdAndTargetProfileId(Long viewerId,String targetProfileId);

    boolean existsByViewerIdAndTargetProfileId(Long viewerId,String targetProfileId);
}
