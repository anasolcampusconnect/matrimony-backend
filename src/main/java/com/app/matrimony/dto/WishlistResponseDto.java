package com.app.matrimony.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WishlistResponseDto {
    private Long id;
    private Long userId;
    private Long targetUserId;
    private LocalDateTime createdAt;
}
