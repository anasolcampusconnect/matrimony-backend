package com.app.matrimony.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserImageResponseDto {
    private Long id;
    private String imageUrl;
    private Long userid;
}
