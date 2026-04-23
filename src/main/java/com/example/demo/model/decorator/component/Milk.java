package com.example.demo.model.decorator.component;
import com.example.demo.model.decorator.coffee.Beverage;


public class Milk extends Condiment{
    public Milk(Beverage beverage){
        super(beverage);
    }

    @Override
    public double getPrice() {
        return beverage.getPrice() + 0.25;
    }

    @Override
    public String getDescription(){
        return beverage.getDescription() + ", " + "Milk" ;
    }

    @Override
    public String toString(){
        return getDescription();
    }
    @Override
    public Beverage cloneObject() {
        return new Milk(this.beverage.cloneObject());
    }
}
