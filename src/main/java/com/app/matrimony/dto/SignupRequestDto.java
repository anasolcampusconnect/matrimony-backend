package com.app.matrimony.dto;

import com.app.matrimony.entity.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SignupRequestDto {

    @NotBlank(message = "Surname is required")
    private String surname;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters long")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
            message = "Password must contain at least one uppercase letter, one number, and one special character")
    private String password;
    @NotBlank(message = "confirmPassword is required")
    @Size(min = 6, message = "confirmPassword must be atleast 6 characters")
    private String confirmPassword;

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

    private MaritalStatus  maritalStatus;

    // Horoscope
    private String gothram;

    private Star star;

    private String padam;

    private Raasi raasi;
}