package com.example.demo.service.observer;

import org.springframework.stereotype.Component;

public interface PriceObserver {
    void updatePrice(double price);
}
