package com.app.matrimony.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "viewed_profiles",
        uniqueConstraints = @UniqueConstraint(columnNames = {"viewerId", "targetProfileId"}))
@Getter
@Setter
public class ViewedProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long viewerId;         // logged-in user
    private String targetProfileId;  // profile being viewed
}