package com.example.demo.model.dto.Response.order_response;


import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.enums.coffee_enums.CondimentEnum;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.List;

/*
    [Product]
*/

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class CoffeeOrderResponse extends OrderResponse{
    private String coffee;
    private List<CondimentEnum> condimentList;
    private Beverage beverage;
    private boolean contains;
}
