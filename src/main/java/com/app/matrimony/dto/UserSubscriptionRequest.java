package com.app.matrimony.dto;
import lombok.Data;

import java.time.LocalDate;
@Data
public class UserSubscriptionRequest {
    private Long userId;
    private Long subscriptionPlanId;
}
