package com.app.matrimony.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FamilyDetailsResponseDto {

    private Long id;

    private String fatherName;
    private String fatherOccupation;

    private String motherName;
    private String motherOccupation;

    private String familyType;
    private String familyStatus;
    private String familyValues;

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

    private String aboutFamily;
}