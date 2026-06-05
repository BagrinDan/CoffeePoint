package com.example.demo.service.bridge.abstraction;

import com.example.demo.model.dto.Request.service_request.SupplementOrderRequest;
import com.example.demo.service.bridge.implementator.Implementer;
import org.springframework.stereotype.Service;

@Service("ICECREAM")
public class IceCreamService extends SupplementService {
    @Override
    public double make() {
        double basePrice = 2.99;
        System.out.println("Processing Ice Cream with base price: " + basePrice);
        return implementer.implement(basePrice);
    }
}
