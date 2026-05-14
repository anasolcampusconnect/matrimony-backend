package com.app.matrimony.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "wishlist")
@Setter
@Getter
public class Wishlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Logged-in user (who adds)
    @Column(nullable = false)
    private Long userId;

    // Target profile (added to wishlist)
    @Column(nullable = false)
    private Long targetUserId;

    private LocalDateTime createdAt = LocalDateTime.now();
}