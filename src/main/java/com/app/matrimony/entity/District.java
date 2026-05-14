package com.app.matrimony.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "districts")
public class District {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "state_id")
    private State state;
}