package com.example.demo.service.order_combo;

import com.example.demo.model.decorator.coffee.Americano;
import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.snack.snack_type.CheesePie;
import com.example.demo.model.snack.snack_type.Snack;

public class EmployeeCombo extends ComboOrder{

    @Override
    protected Beverage createCoffee() {
        return new Americano();
    }

    @Override
    protected Snack createSnack() {
        return new CheesePie();
    }
}
