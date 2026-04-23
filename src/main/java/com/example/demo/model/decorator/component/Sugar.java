package com.example.demo.model.decorator.component;
import com.example.demo.model.decorator.coffee.Beverage;


public class Sugar extends Condiment {
    public Sugar(Beverage beverage){
        super(beverage);
    }

    @Override
    public double getPrice() {
        return beverage.getPrice() + 0.15;
    }

    @Override
    public String getDescription(){
        return beverage.getDescription() + ", " + "Sugar" ;
    }

    @Override
    public String toString(){
        return getDescription();
    }

    @Override
    public Beverage cloneObject() {
        return new Sugar(this.beverage.cloneObject());
    }
}
