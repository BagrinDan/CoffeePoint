package com.example.demo.service.bridge.abstraction;

import com.example.demo.service.bridge.implementator.Implementer;
import org.springframework.stereotype.Service;

@Service("TEA")
public class TeaService extends SupplementService {
    @Override
    public double make() {
        double basePrice = 1.99;
        System.out.println("Processing Ice Cream with base price: " + basePrice);
        return implementer.implement(basePrice);
    }
}
