package com.example.demo.service.factory.factories;

import com.example.demo.model.decorator.coffee.Americano;
import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.enums.coffee_enums.CoffeeEnum;
import org.springframework.stereotype.Component;

/*
    [Concrete Factory]
    This class is responsible to create product (coffee Americano mama miya)
*/

@Component
public class AmericanoFactory implements CoffeeFactory {

    @Override
    public CoffeeEnum getType() {
        return CoffeeEnum.AMERICANO;
    }

    @Override
    public Beverage create() {
        return new Americano();
    }
}
