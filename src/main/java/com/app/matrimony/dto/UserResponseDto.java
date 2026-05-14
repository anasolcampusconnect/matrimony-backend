package com.app.matrimony.dto;

import com.app.matrimony.entity.*;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDto {
    private Long id;
    private String surname;

    private String profileId;
    private String name;
    private String phoneNumber;


    private String email;

    private ProfileCreatedFor profileCreatedFor;

    private Gender gender;

    // DOB
    private Integer birthDay;
    private Integer birthMonth;
    private Integer birthYear;

    // Time Of Birth
    private Integer birthHour;
    private Integer birthMinute;
    private String birthPeriod;

    private String birthPlace;

    private String height;

    private String weight;

    private Complexion complexion;

    private MaritalStatus maritalStatus;

    // Horoscope
    private String gothram;

    private Star star;

    private String padam;

    private Raasi raasi;

    private List<String> images;

    private String education;
    private String educationInDetail;

    private String annualIncome;
    private String nativePlace;
    private String introduceYourSelf;

    private String profession;
}