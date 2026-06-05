package com.example.demo.service.facade;

import com.example.demo.model.enums.combo_enums.ComboEnum;
import org.springframework.stereotype.Service;

@Service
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
