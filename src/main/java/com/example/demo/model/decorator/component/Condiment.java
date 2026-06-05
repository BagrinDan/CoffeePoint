package com.example.demo.model.decorator.component;
import com.example.demo.model.decorator.coffee.Beverage;

/*
    [Component Decorator]
*/

public abstract class Condiment extends Beverage{
    protected String description;
    protected Beverage beverage;

    public Condiment(Beverage beverage){
        this.beverage = beverage;
    }

    public Condiment(){ }
}
