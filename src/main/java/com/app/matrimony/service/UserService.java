package com.app.matrimony.service;


import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.ChangePasswordRequestDto;
import com.app.matrimony.dto.ProfileFilterRequestDto;
import com.app.matrimony.dto.UserRequestDto;
import com.app.matrimony.dto.UserResponseDto;
import com.app.matrimony.entity.*;
import com.app.matrimony.exception.BadRequestException;
import com.app.matrimony.exception.NotFoundException;
import com.app.matrimony.repository.LogoutTokenRepository;
import com.app.matrimony.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final LogoutTokenRepository logoutTokenRepository;

    public UserResponseDto updateUser(JwtUserDetails details,UserRequestDto request) {
        if(details==null){
            throw new BadRequestException("Unauthorized user");
        }
        if(!details.getRole().equals("USER")){
            throw new BadRequestException("You cannot perform this action");
        }
        // Fetch User
        MatrimonyUser user =
                userRepository.findById(details.getId())
                        .orElseThrow(() ->
                                new NotFoundException("User Not Found"));
        if(!details.getProfileId().equals(user.getProfileId())){
            throw new BadRequestException("User cannot access other profiles");
        }

        // Update Fields
        user.setSurname(request.getSurname());

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        user.setProfileCreatedFor(
                request.getProfileCreatedFor()
        );

        user.setGender(request.getGender());

        user.setBirthDay(request.getBirthDay());

        user.setBirthMonth(request.getBirthMonth());

        user.setBirthYear(request.getBirthYear());

        user.setBirthHour(request.getBirthHour());

        user.setBirthMinute(request.getBirthMinute());

        user.setBirthPeriod(request.getBirthPeriod());

        user.setBirthPlace(request.getBirthPlace());

        user.setHeight(request.getHeight());

        user.setWeight(request.getWeight());

        user.setComplexion(request.getComplexion());

        user.setMaritalStatus(request.getMaritalStatus());

        user.setGothram(request.getGothram());

        user.setStar(request.getStar());

        user.setPadam(request.getPadam());

        user.setRaasi(request.getRaasi());
        user.setEducation(Education.valueOf(request.getEducation().toUpperCase()));
        user.setEducationInDetail(request.getEducationInDetail());
        user.setAnnualIncome(request.getAnnualIncome());
        user.setProfession(request.getProfession());
        user.setNativePlace(request.getNativePlace());
        user.setIntroduceYourSelf(request.getIntroduceYourSelf());
//        user.setState(request.getState());
//        user.setDistrict(request.getDistrict());
        // Save Updated User
         MatrimonyUser saved=userRepository.save(user);

        return maptoDto(saved);
    }
    public Page<UserResponseDto> getallBrides(JwtUserDetails details,int page, int size){
        Pageable pageable= PageRequest.of(page,size, Sort.by("id").ascending());
        Page<MatrimonyUser> user=userRepository.findByGender(Gender.FEMALE,pageable);
        return user.map(this::maptoDto);
    }
    public Page<UserResponseDto> getallGrooms(JwtUserDetails details,int page, int size){
        Pageable pageable= PageRequest.of(page,size, Sort.by("id").ascending());
        Page<MatrimonyUser> user=userRepository.findByGender(Gender.MALE,pageable);
        return user.map(this::maptoDto);
    }
    public UserResponseDto getProfile(JwtUserDetails details,String profileId) {
        MatrimonyUser user = userRepository.findByProfileId(profileId)
                .orElseThrow(() -> new NotFoundException("ProfileId doesn't exists"));
        return maptoDto(user);
    }
    public UserResponseDto getUserProfile(JwtUserDetails details){
        MatrimonyUser user = userRepository.findByProfileId(details.getProfileId())
                .orElseThrow(() -> new NotFoundException("ProfileId doesn't exists"));
        return maptoDto(user);
    }
    public String changePassword(JwtUserDetails details, ChangePasswordRequestDto request) {
        MatrimonyUser user = userRepository.findByProfileId(details.getProfileId())
                .orElseThrow(() -> new NotFoundException("User Not Found"));
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new BadRequestException("Old Password is incorrect");
        }
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {

            throw new BadRequestException("New Password and Confirm Password mismatch");
        }
        if (passwordEncoder.matches(request.getNewPassword(), user.getPassword())) {
            throw new BadRequestException("New Password cannot be same as old password");
        }
        String encodedPassword = passwordEncoder.encode(request.getNewPassword());
        user.setPassword(encodedPassword);
        userRepository.save(user);

        return "Password Changed Successfully";
    }
    public String logout(JwtUserDetails details, String token) {

        MatrimonyUser user = userRepository.findByProfileId(details.getProfileId())
                        .orElseThrow(() -> new NotFoundException("User Not Found"));

        user.setActive(false);
        userRepository.save(user);
        LogoutToken logoutToken = LogoutToken.builder()
                        .token(token)
                        .logoutTime(LocalDateTime.now())
                        .build();

        logoutTokenRepository.save(logoutToken);
        return "Logout Successful";
    }
    public Page<UserResponseDto> filterProfiles(int page,int size,ProfileFilterRequestDto request
    ) {
        Pageable pageable = PageRequest.of(page,size, Sort.by("id").descending());
        Page<MatrimonyUser> users = userRepository.findAll(UserSpecification.filterProfiles(request), pageable);
        return users.map(this::maptoDto);
    }

    private UserResponseDto maptoDto(MatrimonyUser request){
        List<String> images =
                request.getImages()
                        .stream()
                        .map(UserImage::getImageUrl)
                        .toList();

        return UserResponseDto.builder()
                .id(request.getId())
                .profileId(request.getProfileId())
                .phoneNumber(request.getPhoneNumber())
                .surname(request.getSurname())
                .name(request.getName())
                .email(request.getEmail())
                .profileCreatedFor(
                        request.getProfileCreatedFor()
                )
                .gender(request.getGender())

                .birthDay(request.getBirthDay())

                .birthMonth(request.getBirthMonth())

                .birthYear(request.getBirthYear())

                .birthHour(request.getBirthHour())

                .birthMinute(request.getBirthMinute())

                .birthPeriod(request.getBirthPeriod())

                .birthPlace(request.getBirthPlace())

                .height(request.getHeight())

                .weight(request.getWeight())

                .complexion(request.getComplexion())

                .maritalStatus(request.getMaritalStatus())

                .gothram(request.getGothram())

                .star(request.getStar())

                .padam(request.getPadam())

                .raasi(request.getRaasi())
                .images(images)

                .education(request.getEducation().name())
                .educationInDetail(request.getEducationInDetail())
                .profession(request.getProfession())
                .nativePlace(request.getNativePlace())
                .introduceYourSelf(request.getIntroduceYourSelf())
                .annualIncome(request.getAnnualIncome())
                .build();
    }
}