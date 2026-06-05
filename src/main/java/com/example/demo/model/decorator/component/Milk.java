package com.example.demo.model.decorator.component;
import com.example.demo.model.decorator.coffee.Beverage;

/*
    [Concrete Condiment]
*/

public class Milk extends Condiment{
    private double price;

    public Milk(Beverage beverage){
        super(beverage);
        this.price = 0.25;
    }

    @Override
    public double getPrice() {
        return beverage.getPrice() + this.price;
    }

    @Override
    public String getDescription(){
        return beverage.getDescription() + ", " + "Milk" ;
    }

    @Override
    public String toString(){
        return getDescription();
    }

}
