package com.app.matrimony.dto;

import com.app.matrimony.entity.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDto {
    @NotBlank(message = "Surname is required")
    private String surname;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email")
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

    private String education;
    private String educationInDetail;

    private String annualIncome;
    private String nativePlace;
    private String introduceYourSelf;

    private String profession;
//    private String state;
//    private String district;
}