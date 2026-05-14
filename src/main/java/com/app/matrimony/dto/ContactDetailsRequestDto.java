package com.app.matrimony.dto;

import lombok.*;

@Getter
@Setter
public class ContactDetailsRequestDto {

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