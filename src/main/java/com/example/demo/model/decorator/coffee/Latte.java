package com.example.demo.model.decorator.coffee;


public class Latte extends Beverage{

    private double price = 2.99;

    public Latte(double price){
        this.price = price;
    }

    public Latte(){
        this.price = 2.99;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getDescription(){
        return "Latte";
    }

    @Override
    public String toString(){
        return "Latte";
    }

}
