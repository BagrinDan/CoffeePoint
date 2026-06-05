package com.example.demo.model.decorator.coffee;

import org.springframework.stereotype.Component;

/*
    [Concrete Component]
*/

@Component
public class Espresso extends Beverage {

    private double price;

    public Espresso(double price){
        this.price = price;
    }

    public Espresso(){
        this.price = 0.99;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getDescription(){
        return "Espresso";
    }

    @Override
    public String toString(){
        return "Espresso";
    }

}
