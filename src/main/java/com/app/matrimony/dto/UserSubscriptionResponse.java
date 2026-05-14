package com.app.matrimony.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserSubscriptionResponse {
    private Long id;

    private Long userId;

    private Long subscriptionPlanId;

    private LocalDate startDate;
    private LocalDate endDate;

    private int contactsUsed;
}
