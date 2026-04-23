package com.example.demo.service.coffee_service.factory;


import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.decorator.coffee.Latte;
import com.example.demo.model.enums.coffee_enums.CoffeeEnum;
import org.springframework.stereotype.Component;

@Component
public class LatteFactory implements CoffeeFactory {

    @Override
    public CoffeeEnum getType() {
        return CoffeeEnum.LATTE;
    }

    @Override
    public Beverage create() {
        return new Latte();
    }
}
