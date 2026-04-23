package com.example.demo.service.order_combo;

import com.example.demo.model.dto.Request.service_request.ComboOrderRequest;
import com.example.demo.model.dto.Response.order_response.ComboOrderResponse;
import com.example.demo.model.enums.combo_enums.ComboEnum;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class OrderComboProvider {

    private final Map<ComboEnum, OrderComboFactory> creators;

    public OrderComboProvider(List<OrderComboFactory> factoryList){
        this.creators = factoryList.stream()
                .collect(Collectors.toMap(OrderComboFactory::getType, f -> f));
    }

    public ComboOrder createCombo(ComboEnum request){
        OrderComboFactory creator = creators.get(request);
        if (creator == null) {
            throw new IllegalArgumentException("[!] Error: Unknown coffee type: " + request);
        }

        return creator.create();
    }
}
