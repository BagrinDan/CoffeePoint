package com.example.demo.model.snack.snack_type;

import lombok.Getter;

/*
    [Concrete Product A]
*/

@Getter
public class CheesePie extends Snack {
    protected String description = "CheesePie";

    @Override
    public double getPrice() {
        return 0.99;
    }
}
