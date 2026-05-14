package com.app.matrimony.dto;

import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class SendOtpRequestDto {

    @Pattern(regexp = "^[6-9]\\d{9}$",
            message = "Invalid mobile number")
    private String phoneNumber;
}