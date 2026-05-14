package com.app.matrimony.config;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JwtUserDetails {
    private Long id;

    private String profileId;

    private String phoneNumber;

    private String role;
}
