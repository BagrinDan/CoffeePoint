package com.example.demo.service.factory.factories;

import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.enums.coffee_enums.CoffeeEnum;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CoffeeFlyweight {
    private final CoffeeProducer factory;
    private final Map<CoffeeEnum, Beverage> flyweightMap;

    public CoffeeFlyweight(CoffeeProducer factory){
        this.factory = factory;
        this.flyweightMap = new ConcurrentHashMap<>();
    }

    public Beverage getCoffeeType(CoffeeEnum type) {
        return flyweightMap.computeIfAbsent(type, factory::createCoffee);
    }

    public boolean contains(CoffeeEnum type){
        return this.flyweightMap.containsKey(type);
    }
}
