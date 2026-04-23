package com.example.demo.service.inteface.service_interfaces;

import java.math.BigDecimal;
import java.time.DayOfWeek;

public interface DiscountService {
    BigDecimal makeDiscount(BigDecimal price);

    boolean isDiscountTime(DayOfWeek dayOfWeek);

    BigDecimal getDiscount();

}
