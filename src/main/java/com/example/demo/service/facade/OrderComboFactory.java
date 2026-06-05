package com.example.demo.service.facade;

import com.example.demo.model.enums.combo_enums.ComboEnum;

public interface OrderComboFactory {
    ComboEnum getType();
    ComboOrder create();
}
