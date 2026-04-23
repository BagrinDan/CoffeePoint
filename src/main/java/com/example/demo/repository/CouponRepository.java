package com.example.demo.repository;

import com.example.demo.model.entity.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface CouponRepository extends JpaRepository<Coupon, Long> {
    Optional<Coupon> findByCodeAndActiveTrueAndExpiryDateAfter(String code, LocalDate date);
}
