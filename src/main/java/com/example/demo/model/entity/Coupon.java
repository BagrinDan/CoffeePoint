package com.example.demo.model.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Entity
@Table(name = "coupons")
@Data
@EqualsAndHashCode(callSuper = true)

public class Coupon extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "coupon_name", nullable = false, length = 30)
    private String code;

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false, name = "expiry_date")
    private LocalDate expiryDate = LocalDate.now().plusDays(10);



    public Coupon(User user, String code){
        this.user = user;
        this.code = code;
    }

    public Coupon() {}
}
