package com.app.matrimony.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubscriptionResponse {
    private Long id;
    private String name; // SPECIAL, GOLD, DIAMOND
    private double price;
    private int durationDays;
    private int contactLimit;

    private boolean profileReference;
    private boolean unlimitedSearch;
    private boolean uploadPhotos;
}
