package com.example.demo.service.order_combo;

import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.snack.snack_type.Snack;
import lombok.Data;


@Data
public abstract class ComboOrder {
    protected abstract Beverage createCoffee();
    protected abstract Snack createSnack();

    protected double getPrice() {
        return createCoffee().getPrice() + createSnack().getPrice();
    }

    public String getComboDescription() {
        return createCoffee().getDescription() + ", " + createSnack().getDescription();
    }
}
