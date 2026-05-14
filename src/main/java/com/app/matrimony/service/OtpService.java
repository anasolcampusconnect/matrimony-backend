package com.app.matrimony.service;

import com.app.matrimony.dto.OtpResponseDto;
import com.app.matrimony.entity.Otp;
import com.app.matrimony.exception.BadRequestException;
import com.app.matrimony.exception.NotFoundException;
import com.app.matrimony.repository.OtpRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpRepository otpRepository;

    private final SmsService twilioSmsService;

public OtpResponseDto sendOtp(String phoneNumber) {

    // Check Existing Verification
    Otp existingVerification =
            otpRepository
                    .findTopByPhoneNumberOrderByIdDesc(
                            phoneNumber
                    )
                    .orElse(null);

    // Already Verified
    if (existingVerification != null
            && Boolean.TRUE.equals(
            existingVerification.getVerified()
    )) {

        return OtpResponseDto.builder()
                .verified(true)
                .message(
                        "Phone Number Already Verified"
                )
                .build();
    }

    // Generate OTP
    String otp = String.valueOf(
            100000 + new Random().nextInt(900000)
    );

    // Save OTP
    Otp verification =
            Otp.builder()
                    .phoneNumber(phoneNumber)
                    .otp(otp)
                    .verified(false)
                    .expiryTime(
                            LocalDateTime.now()
                                    .plusMinutes(5)
                    )
                    .build();

    otpRepository.save(verification);

    // Send SMS
    twilioSmsService.sendSms(
            "+91" + phoneNumber,
            otp
    );

    return OtpResponseDto.builder()
            .verified(false)
            .message("OTP Sent Successfully")
            .build();
}

    public Boolean verifyOtp(
            String phoneNumber,
            String otp
    ) {

        Otp verification =
                otpRepository
                        .findTopByPhoneNumberOrderByIdDesc(
                                phoneNumber
                        )
                        .orElseThrow(() ->
                                new NotFoundException(
                                        "OTP not found"
                                ));

        if (verification.getExpiryTime()
                .isBefore(LocalDateTime.now())) {

            throw new BadRequestException(
                    "OTP Expired"
            );
        }

        if (!verification.getOtp().equals(otp)) {

            throw new BadRequestException(
                    "Invalid OTP"
            );
        }

        verification.setVerified(true);

        otpRepository.save(verification);

        return true;
    }
}
