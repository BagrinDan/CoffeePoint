package com.example.demo.service.proxy;

import com.example.demo.model.dto.Request.service_request.CoffeeOrderRequest;
import com.example.demo.model.dto.Response.order_response.CoffeeOrderResponse;
import com.example.demo.service.factory.CoffeeServiceImpl;
import com.example.demo.service.factory.CoffeeService;



public class ProxyCoffee implements CoffeeService {
    private final CoffeeServiceImpl coffeeService;

    public ProxyCoffee(CoffeeServiceImpl coffeeService){
        this.coffeeService = coffeeService;
    }

    @Override
    public CoffeeOrderResponse order(CoffeeOrderRequest orderRequest) {
        if(orderRequest.getCondimentEnum() != null && orderRequest.getCondimentEnum().size() > 5){
            throw new IllegalArgumentException("[*] No more than 5 condiment");
        }
        return coffeeService.order(orderRequest);
    }
}
