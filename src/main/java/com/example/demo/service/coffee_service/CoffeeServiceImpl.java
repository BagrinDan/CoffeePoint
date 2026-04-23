package com.example.demo.service.coffee_service;

import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.dto.Response.builder_order.CoffeeResponseBuilder;
import com.example.demo.model.dto.Response.order_response.CoffeeOrderResponse;
import com.example.demo.model.enums.coffee_enums.CoffeeEnum;
import com.example.demo.service.DiscountServiceImpl;
import com.example.demo.service.coffee_service.factory.CoffeeProducer;
import com.example.demo.model.dto.Request.service_request.CoffeeOrderRequest;
import com.example.demo.model.decorator.component.CondimentFactory;

import com.example.demo.model.enums.coffee_enums.CondimentEnum;

import com.example.demo.service.inteface.service_interfaces.CoffeeService;
import com.example.demo.service.inteface.service_interfaces.DiscountService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


/**
 * Coffee BL Service.
 * Creates coffee with condiments base on [Factory Method] and [Decorator].
 **/


// Proxy: Condiment, Discount

@Service
@AllArgsConstructor
public class CoffeeServiceImpl implements CoffeeService {
    private final CoffeeProducer factory;
    private final Map<CoffeeEnum, Beverage> flyweightMap = new ConcurrentHashMap<>();

    // Create order
    public CoffeeOrderResponse order(CoffeeOrderRequest orderRequest){
        // Create beverage
        Beverage beverage = this.getCoffeeType(orderRequest.getCoffeeType());
        List<CondimentEnum> condimentEnumList = orderRequest.getCondimentEnum();

        if(condimentEnumList != null && !condimentEnumList.isEmpty()){
            ListIterator<CondimentEnum> listIterator = condimentEnumList.listIterator(); // ITERATOR

            // Decorate beverage with condiment/condiments
            while(listIterator.hasNext()){
                CondimentEnum condimentEnum = listIterator.next();
                beverage = CondimentFactory.addCondiment(beverage, condimentEnum);
            }
        }

        // TODO: Save in bd

        return new CoffeeResponseBuilder()
                .coffee(beverage.getDescription())
                .condimentList(condimentEnumList)
                .price(beverage.getPrice())
                .beverage(beverage)
                .build();
    }

    private Beverage getCoffeeType(CoffeeEnum type){
        return flyweightMap.computeIfAbsent(type, t -> factory.createCoffee(type));
    }
    // TODO: Get orders
    // TODO: Update order
    // TODO: Delete order
}
