package com.example.demo.model.decorator.component;
import com.example.demo.model.decorator.coffee.Beverage;


public class Sugar extends Condiment {

    private final double price;

    public Sugar(Beverage beverage){
        super(beverage);
        this.price = 0.15;
    }


    @Override
    public double getPrice() {
        return beverage.getPrice() + this.price;
    }

    @Override
    public String getDescription(){
        return beverage.getDescription() + ", " + "Sugar" ;
    }

    @Override
    public String toString(){
        return getDescription();
    }

}
