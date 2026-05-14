package com.app.matrimony.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="subscriptionPlan")
@Data
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // SPECIAL, GOLD, DIAMOND
    private double price;
    private int durationDays;
    private int contactLimit;

    private boolean profileReference;
    private boolean unlimitedSearch;
    private boolean uploadPhotos;
}