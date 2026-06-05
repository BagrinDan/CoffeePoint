package com.example.demo.service.facade;

import com.example.demo.model.decorator.coffee.Americano;
import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.decorator.coffee.Latte;
import com.example.demo.model.snack.snack_type.CheesePie;
import com.example.demo.model.snack.snack_type.Snack;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Data
public class EmployeeCombo extends ComboOrder{

    @Override
    protected Beverage createCoffee() {
        return new Latte();
    }

    @Override
    protected Snack createSnack() {
        return new CheesePie();
    }
}
