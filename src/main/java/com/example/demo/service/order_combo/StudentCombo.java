package com.example.demo.service.order_combo;

import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.decorator.coffee.Latte;
import com.example.demo.model.snack.snack_type.ChocolateDonut;
import com.example.demo.model.snack.snack_type.Snack;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Data
public class StudentCombo extends ComboOrder{

    @Override
    protected Beverage createCoffee() {
        return new Latte();
    }

    @Override
    protected Snack createSnack() {
        return new ChocolateDonut();
    }

}
