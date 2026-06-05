package com.example.demo.service.chain_of_resp;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoffeeChainService {

    private final List<OrderHandler> handlers;

    public CoffeeChainService(List<OrderHandler> handlers) {
        this.handlers = handlers;
    }

    public void processOrder(CoffeeOrder order) {
        for (OrderHandler handler : handlers) {
            handler.handle(order);
        }
    }
}
