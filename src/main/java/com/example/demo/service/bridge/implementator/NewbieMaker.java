package com.example.demo.service.bridge.implementator;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("NEWBIE")
public class NewbieMaker implements Implementer {

    @Override
    public double implement(double basePrice) {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return basePrice - 0.50;
    }
}
