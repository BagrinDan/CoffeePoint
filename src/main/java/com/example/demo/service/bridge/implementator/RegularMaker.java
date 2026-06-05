package com.example.demo.service.bridge.implementator;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("REGULAR")
@Primary
public class RegularMaker implements Implementer{
    @Override
    public double implement(double basePrice) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return basePrice;
    }
}
