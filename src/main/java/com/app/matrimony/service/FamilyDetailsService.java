package com.app.matrimony.service;

import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.FamilyDetailsRequestDto;
import com.app.matrimony.dto.FamilyDetailsResponseDto;
import com.app.matrimony.entity.*;
import com.app.matrimony.exception.NotFoundException;
import com.app.matrimony.repository.FamilyDetailsRepository;
import com.app.matrimony.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class FamilyDetailsService {

    private final FamilyDetailsRepository repository;
    private final UserRepository userRepository;
    private final SubscriptionService service;

    public FamilyDetailsResponseDto familyDetails(
            JwtUserDetails details,
            FamilyDetailsRequestDto request
    ) {

        Long userId = details.getId();


        FamilyDetails family = repository.findByUserId(userId);

        if (family == null) {
            // ✅ CREATE
            family = new FamilyDetails();

            MatrimonyUser user = userRepository.findById(userId)
                    .orElseThrow(() -> new NotFoundException("User not found"));

            family.setUser(user);
        }
        family.setFatherName(request.getFatherName());
        family.setFatherOccupation(request.getFatherOccupation());
        family.setMotherName(request.getMotherName());
        family.setMotherOccupation(request.getMotherOccupation());
        family.setFamilyType(FamilyType.valueOf(request.getFamilyType().toUpperCase()));
        family.setFamilyStatus(FamilyStatus.valueOf(request.getFamilyStatus().toUpperCase()));
        family.setFamilyValues(FamilyValues.valueOf(request.getFamilyValues().toUpperCase()));
        family.setBrothersCount(request.getBrothersCount());
        family.setBrothersMarried(request.getBrothersMarried());
        family.setSistersCount(request.getSistersCount());
        family.setSistersMarried(request.getSistersMarried());
        family.setFamilyLocation(request.getFamilyLocation());
        family.setNativePlace(request.getNativePlace());
        family.setFamilyIncome(request.getFamilyIncome());
        family.setOwnHouse(request.getOwnHouse());
        family.setCaste(request.getCaste());
        family.setSubCaste(request.getSubCaste());
        family.setReligion(request.getReligion());
        family.setAboutFamily(request.getAboutFamily());
        FamilyDetails saved = repository.save(family);

        return mapToResponse(saved);
    }
    public FamilyDetailsResponseDto getFamilyDetails(JwtUserDetails details) {

        FamilyDetails fam = repository.findByUserId(details.getId());

        if (fam != null) {
            return mapToResponse(fam);
        } else {
            throw new NotFoundException("Family details not found for this user");
        }
    }
    public FamilyDetailsResponseDto getFamilyProfile(JwtUserDetails details,String profileId) {
        service.validateAndConsume(details.getId(),profileId);
        FamilyDetails fam = repository.findByUserProfileId(profileId)
                .orElseThrow(()->new NotFoundException("User profile not exists"));

        if (fam != null) {
            return mapToResponse(fam);
        } else {
            throw new NotFoundException("Family details not found for this user");
        }
    }
    private FamilyDetailsResponseDto mapToResponse(FamilyDetails f) {
        return FamilyDetailsResponseDto.builder()
                .id(f.getId())
                .fatherName(f.getFatherName())
                .fatherOccupation(f.getFatherOccupation())
                .motherName(f.getMotherName())
                .motherOccupation(f.getMotherOccupation())
                .familyType(f.getFamilyType().name())
                .familyStatus(f.getFamilyStatus().name())
                .familyValues(f.getFamilyValues().name())
                .brothersCount(f.getBrothersCount())
                .brothersMarried(f.getBrothersMarried())
                .sistersCount(f.getSistersCount())
                .sistersMarried(f.getSistersMarried())
                .familyLocation(f.getFamilyLocation())
                .nativePlace(f.getNativePlace())
                .familyIncome(f.getFamilyIncome())
                .ownHouse(f.getOwnHouse())
                .caste(f.getCaste())
                .subCaste(f.getSubCaste())
                .religion(f.getReligion())
                .aboutFamily(f.getAboutFamily())
                .build();
    }
}