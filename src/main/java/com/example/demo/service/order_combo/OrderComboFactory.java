package com.example.demo.service.order_combo;

import com.example.demo.model.dto.Request.service_request.ComboOrderRequest;
import com.example.demo.model.enums.coffee_enums.CoffeeEnum;
import com.example.demo.model.enums.combo_enums.ComboEnum;

public interface OrderComboFactory {
    ComboEnum getType();
    ComboOrder create();
}
