package com.example.demo.model.decorator.coffee;
import com.example.demo.model.composite.OrderComponent;
import com.example.demo.service.observer.PriceObserver;
import lombok.Getter;

/*
* [Interface]
* Abstract class that defines base behavior for [Concrete Factories]
*/

@Getter
public abstract class Beverage implements OrderComponent {
    protected String description = "Unknown Beverage";

    @Override
    public abstract double getPrice();

    public String toString(){
        return getDescription();
    }
}
