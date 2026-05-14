package com.app.matrimony.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OtpResponseDto {

    private boolean verified;

    private String message;
}