package com.example.demo.service.order_combo;

import com.example.demo.model.enums.combo_enums.ComboEnum;

public class EmployeeComboFabric implements OrderComboFactory {
    @Override
    public ComboEnum getType() {
        return ComboEnum.EMPLOYEE;
    }

    @Override
    public ComboOrder create() {
        return new EmployeeCombo();
    }
}
