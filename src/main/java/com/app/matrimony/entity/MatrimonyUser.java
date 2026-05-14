package com.app.matrimony.entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "matrimony_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MatrimonyUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Dynamic Profile ID
    @Column(unique = true, nullable = false)
    private String profileId;

    // Basic Details
    private String surname;

    private String name;

    @Column(unique = true)
    private String email;

    private String password;
    @Enumerated(EnumType.STRING)
    private ProfileCreatedFor profileCreatedFor;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    // DOB
    private Integer birthDay;

    private Integer birthMonth;

    private Integer birthYear;

    // Time Of Birth
    private Integer birthHour;

    private Integer birthMinute;

    private String birthPeriod; // AM / PM

    // Personal Details
    private String birthPlace;

    private String height;

    private String weight;

    @Enumerated(EnumType.STRING)
    private Complexion complexion;

    @Enumerated(EnumType.STRING)
    private MaritalStatus maritalStatus;

    // Horoscope Details
    private String gothram;

    @Enumerated(EnumType.STRING)
    private Star star;

    private String padam;

    @Enumerated(EnumType.STRING)
    private Raasi raasi;

    // Extra Details
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private Education education;
    private String educationInDetail;

    private String annualIncome;
    private String nativePlace;
    private String introduceYourSelf;

    private String profession;

    private Boolean active = true;
    @Enumerated(EnumType.STRING)
    private IndianState state;

    private String district;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {

        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();

        if (this.profileId == null || this.profileId.isEmpty()) {

            // Example: MATRI8F3A2D
            this.profileId = "MATRI" +
                    UUID.randomUUID()
                            .toString()
                            .replace("-", "")
                            .substring(0, 6)
                            .toUpperCase();
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<UserImage> images;
}