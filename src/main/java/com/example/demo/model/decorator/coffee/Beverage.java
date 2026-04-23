package com.example.demo.model.decorator.coffee;
import com.example.demo.model.composite.OrderComponent;
import lombok.Getter;


@Getter
public abstract class Beverage implements Prototype, OrderComponent {
    protected String description = "Unknown Beverage";

    @Override
    public abstract double getPrice();

    public String toString(){
        return getDescription();
    }

    @Override
    public abstract Beverage cloneObject();
}
