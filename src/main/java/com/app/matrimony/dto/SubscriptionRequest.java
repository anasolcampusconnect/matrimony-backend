package com.app.matrimony.dto;

import lombok.*;

@Setter
@Getter
public class SubscriptionRequest {
    private String name;
    private double price;
    private int durationDays;
    private int contactLimit;
    private boolean profileReference;
    private boolean unlimitedSearch;
    private boolean uploadPhotos;
}
