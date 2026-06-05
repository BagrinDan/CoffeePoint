package com.example.demo.service;


import com.example.demo.service.inteface.service_interfaces.DiscountService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

@Service
public class DiscountServiceImpl implements DiscountService {

    private final BigDecimal discount = new BigDecimal("0.1");
    private final DayOfWeek discountTime = DayOfWeek.THURSDAY; // FRIDAY

    @Override
    public BigDecimal makeDiscount(BigDecimal price){
        BigDecimal multiplier = BigDecimal.ONE.subtract(discount);
        return price.multiply(multiplier);
    }

    @Override
    public boolean isDiscountTime(DayOfWeek dayOfWeek){
        return dayOfWeek == discountTime;
    }

    @Override
    public BigDecimal getDiscount(){
        return this.discount;
    }
}
