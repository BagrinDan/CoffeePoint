package com.example.demo.service.factory;

import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.dto.Response.builder_order.CoffeeResponseBuilder;
import com.example.demo.model.dto.Response.order_response.CoffeeOrderResponse;
import com.example.demo.service.factory.factories.CoffeeFlyweight;
import com.example.demo.model.dto.Request.service_request.CoffeeOrderRequest;
import com.example.demo.model.decorator.component.CondimentFactory;

import com.example.demo.model.enums.coffee_enums.CondimentEnum;

import com.example.demo.service.factory.iterator.CondimentIterator;
import com.example.demo.service.factory.iterator.IteratorP;
import lombok.AllArgsConstructor;

import java.util.List;


/**
 * Coffee BL Service.
 * Creates coffee using
 **/


// Proxy: Condiment, Discount

@AllArgsConstructor
public class CoffeeServiceImpl implements CoffeeService {

    public CoffeeFlyweight flyweight;

    public CoffeeOrderResponse order(CoffeeOrderRequest orderRequest){
        boolean contains = flyweight.contains(orderRequest.getCoffeeType());

        // Create beverage
        Beverage beverage = flyweight.getCoffeeType(orderRequest.getCoffeeType());
        // Init condiment list
        List<CondimentEnum> condimentEnumList = orderRequest.getCondimentEnum();

        if(condimentEnumList != null && !condimentEnumList.isEmpty()){
            IteratorP<CondimentEnum> listIterator = new CondimentIterator(condimentEnumList);

            // Decorate beverage with condiment/condiments
            while(listIterator.hasNext()){
                CondimentEnum condimentEnum = listIterator.next();
                beverage = CondimentFactory.addCondiment(beverage, condimentEnum);
            }
        }


        return new CoffeeResponseBuilder()
                .coffee(beverage.getDescription())
                .condimentList(condimentEnumList)
                .price(beverage.getPrice())
                .beverage(beverage)
                .contains(contains)
                .build();
    }
}
