package com.example.demo.model.dto.Response.order_response;


import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Data
@Getter
@SuperBuilder
@NoArgsConstructor
public abstract class OrderResponse {
    protected BigDecimal price;
}
