package com.app.matrimony.dto;

import lombok.Data;

@Data
public class VerifyOtpRequestDto {

    private String phoneNumber;

    private String otp;
}