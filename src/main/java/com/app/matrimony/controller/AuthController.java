package com.app.matrimony.controller;

import com.app.matrimony.dto.*;
import com.app.matrimony.service.AuthService;
import com.app.matrimony.service.OtpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final OtpService otpService;
    private final AuthService authService;

    @PostMapping("/send-otp")
    public OtpResponseDto sendOtp(
            @Valid @RequestBody SendOtpRequestDto request
    ) {
        return otpService.sendOtp(request.getPhoneNumber());
    }

    @PostMapping("/verify-otp")
    public Boolean verifyOtp(
            @RequestBody VerifyOtpRequestDto request
    ) {
        return otpService.verifyOtp(request.getPhoneNumber(),request.getOtp());
    }

    @PostMapping("/signup/{phoneNumber}")
    public String signup(
            @PathVariable String phoneNumber,
            @Valid @RequestBody SignupRequestDto request
    ) {
        return authService.signup(request,phoneNumber);
    }
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest dto){
        return authService.login(dto);
    }
}