package com.example.demo.model.snack.snack_type;

import com.example.demo.model.composite.OrderComponent;
import com.example.demo.model.enums.snack_enums.SnackEnum;
import lombok.Getter;

/*
    [Concrete product]
*/

@Getter
public abstract class Snack implements OrderComponent {
    protected String description = "Unknown snack";

    public abstract double getPrice();

    public String toString(){
        return getDescription();
    }
}
