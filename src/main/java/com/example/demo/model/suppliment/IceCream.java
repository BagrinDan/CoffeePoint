package com.example.demo.model.suppliment;

import java.math.BigDecimal;

public class IceCream implements SupplementItem{
    private final double price = 1;

    @Override
    public double getPrice() {
        return this.price;
    }
}
