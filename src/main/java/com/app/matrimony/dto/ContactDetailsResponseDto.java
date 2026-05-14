package com.app.matrimony.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ContactDetailsResponseDto {

    private Long id;

    private String phoneNumber;
    private String alternatePhoneNumber;
    private String email;

    private String address;
    private String city;
    private String state;
    private String district;
    private String country;
    private String pincode;

}