package com.example.demo.model.decorator.coffee;


import com.example.demo.model.composite.OrderComponent;

public class Americano extends Beverage  {
    @Override
    public double getPrice() {
        return 1.99;
    }

    @Override
    public String getDescription(){
        return "Americano";
    }

    @Override
    public String toString(){
        return "Americano";
    }

    // Prototype
    @Override
    public Beverage cloneObject() {
        return new Americano();
    }
}
