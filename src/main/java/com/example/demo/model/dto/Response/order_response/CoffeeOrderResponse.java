package com.example.demo.model.dto.Response.order_response;


import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.enums.coffee_enums.CondimentEnum;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class CoffeeOrderResponse extends OrderResponse{
    private String coffee;
    private List<CondimentEnum> condimentList;
    private Beverage beverage;
}
