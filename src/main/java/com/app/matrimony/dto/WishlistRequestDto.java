package com.app.matrimony.dto;

import lombok.Data;

@Data
public class WishlistRequestDto {
    private Long userId;
    private Long targetUserId;
}
