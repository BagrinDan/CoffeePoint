package com.example.demo.service.command;

import com.example.demo.model.dto.Request.service_request.CoffeeOrderRequest;
import com.example.demo.model.dto.Response.order_response.CoffeeOrderResponse;
import com.example.demo.model.enums.coffee_enums.CoffeeEnum;
import jakarta.persistence.criteria.Order;

public interface CoffeeCommand {
    CoffeeOrderResponse execute(CoffeeOrderRequest context);
    CoffeeEnum getCommandName();
}

