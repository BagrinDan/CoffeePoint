package com.example.demo.service.factory.factories;

import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.enums.coffee_enums.CoffeeEnum;


/*
    [Abstract factory]
    This interface defines behavior for [Concrete Factories]
    - getType() - need to find factory by map (registry patter)
    - create() - allows to factories to create [Concrete Product]
*/

public interface CoffeeFactory {
    CoffeeEnum getType();
    Beverage create();
}
