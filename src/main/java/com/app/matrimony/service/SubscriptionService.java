package com.app.matrimony.service;
import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.SubscriptionRequest;
import com.app.matrimony.dto.SubscriptionResponse;
import com.app.matrimony.dto.UserSubscriptionRequest;
import com.app.matrimony.dto.UserSubscriptionResponse;
import com.app.matrimony.entity.MatrimonyUser;
import com.app.matrimony.entity.SubscriptionPlan;
import com.app.matrimony.entity.UserSubscription;
import com.app.matrimony.entity.ViewedProfile;
import com.app.matrimony.exception.BadRequestException;
import com.app.matrimony.exception.NotFoundException;
import com.app.matrimony.repository.SubscriptionPlanRepository;
import com.app.matrimony.repository.UserRepository;
import com.app.matrimony.repository.UserSubscriptionRepository;
import com.app.matrimony.repository.ViewedProfileRepository;
import jakarta.persistence.ManyToOne;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class SubscriptionService {
    private final SubscriptionPlanRepository subrepo;
    private final UserSubscriptionRepository userRepo;
    private final ViewedProfileRepository viewedRepo;
    private final UserRepository repository;


    public SubscriptionResponse create(SubscriptionRequest dto){
        SubscriptionPlan sub=new SubscriptionPlan();
        sub.setName(dto.getName());
        sub.setPrice(dto.getPrice());
        sub.setDurationDays(dto.getDurationDays());
        sub.setContactLimit(dto.getContactLimit());
        sub.setProfileReference(dto.isProfileReference());
        sub.setUnlimitedSearch(dto.isUnlimitedSearch());
        sub.setUploadPhotos(dto.isUploadPhotos());
        SubscriptionPlan saved=subrepo.save(sub);
        return maptoDto(saved);
    }
    public Page<SubscriptionResponse> getAll(JwtUserDetails details, int page, int size){
        Pageable pageable= PageRequest.of(page,size,Sort.by("id").ascending());
        Page<SubscriptionPlan> plan=subrepo.findAll(pageable);
        return plan.map(this::maptoDto);
    }

    public void validateAndConsume(Long viewerId,String targetProfileId) {

        // ✅ 1. OWN PROFILE → DO NOTHING
        MatrimonyUser user=repository.findById(viewerId)
                .orElseThrow(()->new NotFoundException("User not Found"));
        if(user.getProfileId().equals(targetProfileId)){
            return;
        }
        // ✅ Check already viewed
        boolean alreadyViewed = viewedRepo
                .existsByViewerIdAndTargetProfileId(viewerId, targetProfileId);

        if (alreadyViewed) {
            return; // 🔥 DO NOT CONSUME AGAIN
        }

        // ✅ Get subscription
        UserSubscription sub = userRepo.findByUserId(viewerId)
                .orElseThrow(() -> new NotFoundException("No active subscription"));

        // ✅ Expiry check
        if (sub.getEndDate().isBefore(LocalDate.now())) {
            throw new BadRequestException("Subscription expired");
        }

        int used = sub.getContactsUsed();
        int limit = sub.getPlan().getContactLimit();

        // ✅ Limit check
        if (used >= limit) {
            throw new BadRequestException("Contact limit exceeded");
        }

        // ✅ Consume 1
        sub.setContactsUsed(used + 1);
        userRepo.save(sub);

        // ✅ Save viewed profile
        ViewedProfile view = new ViewedProfile();
        view.setViewerId(viewerId);
        view.setTargetProfileId(targetProfileId);

        viewedRepo.save(view);
    }
    private UserSubscriptionResponse maptoUser(UserSubscription u){
        return UserSubscriptionResponse.builder()
                .id(u.getId())
                .userId((u.getUserId()))
                .subscriptionPlanId(u.getPlan().getId())
                .startDate(u.getStartDate())
                .endDate(u.getEndDate())
                .contactsUsed(u.getContactsUsed())
                .build();

    }
    private SubscriptionResponse maptoDto(SubscriptionPlan plan){
        return SubscriptionResponse.builder()
                .id(plan.getId())
                .name(plan.getName())
                .price(plan.getPrice())
                .contactLimit(plan.getContactLimit())
                .durationDays(plan.getDurationDays())
                .profileReference(plan.isProfileReference())
                .uploadPhotos(plan.isUploadPhotos())
                .unlimitedSearch(plan.isUnlimitedSearch())
                .build();
    }
}
