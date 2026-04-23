package com.example.demo.service.order_combo;

import com.example.demo.model.enums.combo_enums.ComboEnum;
import org.springframework.stereotype.Service;


@Service
public class StudentComboFabric implements OrderComboFactory{
    @Override
    public ComboEnum getType() {
        return ComboEnum.STUDENT;
    }

    @Override
    public ComboOrder create() {
        return new StudentCombo();
    }
}
