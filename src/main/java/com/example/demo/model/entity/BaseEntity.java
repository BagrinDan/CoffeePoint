package com.example.demo.model.entity;


import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@MappedSuperclass
@Setter
@Getter
@SuperBuilder
public abstract class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Builder.Default
    @Column(nullable = false, unique = true)
    private UUID uuid = UUID.randomUUID();

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @Builder.Default
    @Column(name = "create_date",nullable = false)
    private LocalDateTime createDate = LocalDateTime.now();

    public BaseEntity() {
        this.createDate = LocalDateTime.now(); // Ensure it's set on manual instantiation
        this.uuid = UUID.randomUUID();
        this.isActive = true;
    }
}