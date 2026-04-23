package com.example.demo.model.dto.Response.order_response;

import com.example.demo.model.decorator.coffee.Beverage;
import com.example.demo.model.enums.coffee_enums.CondimentEnum;
import com.example.demo.model.snack.packing_type.Packing;
import com.example.demo.model.snack.snack_type.Snack;
import com.example.demo.service.order_combo.ComboOrder;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.List;


@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class ComboOrderResponse extends OrderResponse{
    private String description;
    private BigDecimal discountPrice;
    private BigDecimal discount;
}
