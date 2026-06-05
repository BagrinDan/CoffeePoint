package com.example.demo.service.command;

import com.example.demo.model.decorator.coffee.Espresso;
import com.example.demo.model.dto.Request.service_request.CoffeeOrderRequest;
import com.example.demo.model.dto.Response.order_response.CoffeeOrderResponse;
import com.example.demo.model.enums.coffee_enums.CoffeeEnum;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MakeEspresso implements CoffeeCommand{
    @Override
    public CoffeeOrderResponse execute(CoffeeOrderRequest context) {
        return CoffeeOrderResponse.builder().
                beverage(new Espresso()).
                coffee("Espresso").
                price(new BigDecimal(1.99)).
                build();
    }

    @Override
    public CoffeeEnum getCommandName() {
        return CoffeeEnum.ESPRESSO;
    }
}
