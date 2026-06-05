package com.example.demo.service.bridge.implementator;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("PRO")
@Primary
public class ProMaker implements Implementer{
    @Override
    public double implement(double basePrice) {
        System.out.println("Preparing order instantly by Pro!");
        return basePrice + 1.25;
    }
}
