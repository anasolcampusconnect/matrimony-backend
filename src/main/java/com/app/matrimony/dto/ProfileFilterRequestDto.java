package com.app.matrimony.dto;

import com.app.matrimony.entity.Gender;
import com.app.matrimony.entity.MaritalStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileFilterRequestDto {

    // Mandatory
    private Integer ageFrom;

    private Integer ageTo;

    private Gender gender;

    private MaritalStatus maritalStatus;

    private String heightFrom;

    private String heightTo;

    private String education;

    private String country;

    private String state;

    private String district;

}