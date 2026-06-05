package com.example.demo.service.chain_of_resp;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(3)
public class DeliveryHandler implements OrderHandler {
    @Override
    public void handle(CoffeeOrder order) {
        if (order.isReady()) {
            System.out.println("!!!!!!!!!!!!!!!!!!!!!!Order is served! Enjoy your " + order.getType());
        }
    }
}
