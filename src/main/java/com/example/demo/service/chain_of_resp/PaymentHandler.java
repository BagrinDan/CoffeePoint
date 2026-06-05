package com.example.demo.service.chain_of_resp;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1) // Определяем последовательность
public class PaymentHandler implements OrderHandler {
    @Override
    public void handle(CoffeeOrder order) {
        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!Checking payment...");
        order.setPaid(true);
    }
}
