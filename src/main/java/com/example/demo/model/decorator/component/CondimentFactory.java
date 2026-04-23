package com.example.demo.model.decorator.component;

import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.enums.coffee_enums.CondimentEnum;
import org.springframework.stereotype.Component;


// Example of Simple Factory
// I know for sure that i will have no more than 2 condiments
@Component
public class CondimentFactory {
    public static Beverage addCondiment(Beverage beverage, CondimentEnum condiment){
        return switch (condiment){
            case MILK -> new Milk(beverage);
            case SUGAR -> new Sugar(beverage);
        };
    }
}
