package com.app.matrimony.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContactDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String phoneNumber;
    private String alternatePhoneNumber;
    private String email;

    private String address;
    private String city;
    @Enumerated(EnumType.STRING)
    private IndianState state;
    private String district;
    private String country;
    private String pincode;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private MatrimonyUser user;
}