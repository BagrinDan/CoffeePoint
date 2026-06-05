package com.example.demo.service.chain_of_resp;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class PreparationHandler implements OrderHandler {
    @Override
    public void handle(CoffeeOrder order) {
        if (order.isPaid()) {
            System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!Brewing coffee: " + order.getType());
            order.setReady(true);
        }
    }
}
