package com.app.matrimony.service;

import com.app.matrimony.config.JwtUserDetails;
import com.app.matrimony.dto.ChangePasswordRequestDto;
import com.app.matrimony.dto.LoginRequest;
import com.app.matrimony.dto.SignupRequestDto;
import com.app.matrimony.entity.MatrimonyUser;
import com.app.matrimony.exception.AlreadyExistsException;
import com.app.matrimony.exception.BadRequestException;
import com.app.matrimony.exception.NotFoundException;
import com.app.matrimony.repository.OtpRepository;
import com.app.matrimony.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final OtpRepository otpRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public String signup(
            SignupRequestDto request,
            String phoneNumber
    ) {

        // Check already registered
        if (userRepository.existsByPhoneNumber(phoneNumber)) {

            throw new AlreadyExistsException(
                    "Phone Number Already Registered"
            );
        }

        // Check Email
        if (userRepository.existsByEmail(request.getEmail())) {

            throw new AlreadyExistsException(
                    "Email Already Exists"
            );
        }

        // Check OTP Verification
        boolean otpVerification = otpRepository.existsTopByPhoneNumberAndVerifiedTrueOrderByIdDesc(phoneNumber);

        if (!otpVerification) {

            throw new BadRequestException(
                    "Phone Number Not Verified"
            );
        }
        if(!request.getPassword().equals(request.getConfirmPassword())){
            throw new BadRequestException(
                    "Passwords mismatch"
            );
        }

        // Create User
        MatrimonyUser user = MatrimonyUser.builder()

                .profileId(generateProfileId())

                .phoneNumber(phoneNumber)

                .surname(request.getSurname())

                .name(request.getName())

                .email(request.getEmail())

                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )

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

                .createdAt(LocalDateTime.now())

                .build();

        userRepository.save(user);

        return "User Registered Successfully";
    }

    // Dynamic Profile ID
    private String generateProfileId() {

        return "MATRI" + UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 6)
                        .toUpperCase();
    }
    public String login(LoginRequest dto) {
        boolean otpVerification = otpRepository.existsTopByPhoneNumberAndVerifiedTrueOrderByIdDesc(dto.getPhoneNumber());

        if (!otpVerification) {

            throw new BadRequestException(
                    "Phone Number Not Verified"
            );
        }
        MatrimonyUser user = userRepository.findByPhoneNumber(dto.getPhoneNumber())
                .orElseThrow(() -> new NotFoundException("User not exists"));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new BadRequestException("Invalid credentials");
        }

        user.setActive(true);
        userRepository.save(user);
        return jwtService.generateToken(user);
    }

}