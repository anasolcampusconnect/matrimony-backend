package com.app.matrimony.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FamilyDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fatherName;
    private String fatherOccupation;

    private String motherName;
    private String motherOccupation;

    @Enumerated(EnumType.STRING)
    private FamilyType familyType;

    @Enumerated(EnumType.STRING)
    private FamilyStatus familyStatus;

    @Enumerated(EnumType.STRING)
    private FamilyValues familyValues;

    private int brothersCount;
    private int brothersMarried;

    private int sistersCount;
    private int sistersMarried;

    private String familyLocation;
    private String nativePlace;

    private String familyIncome;
    private Boolean ownHouse;

    private String caste;
    private String subCaste;
    private String religion;

    @Column(length = 1000)
    private String aboutFamily;

    // 🔗 Link with User
    @OneToOne
    @JoinColumn(name = "user_id")
    private MatrimonyUser user;
}