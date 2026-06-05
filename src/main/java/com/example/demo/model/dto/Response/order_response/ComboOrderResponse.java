package com.example.demo.model.dto.Response.order_response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;


@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class ComboOrderResponse extends OrderResponse{
    private String description;
    private BigDecimal discountPrice;
    private BigDecimal discount;
}
