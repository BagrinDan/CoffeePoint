package com.example.demo.model.decorator.coffee;


/*
    [Concrete Product]
    This class is concrete product, that we want to create
*/

public class Americano extends Beverage {
    private final double price;

    public Americano(double price) {
        this.price = price;
    }

    public Americano() {
        this.price = 1.99;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getDescription() {
        return "Americano";
    }

}
