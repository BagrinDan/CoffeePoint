package com.example.demo.model.dto.Response.order_response;

import com.example.demo.model.snack.packing_type.Packing;
import com.example.demo.model.snack.snack_type.Snack;
import lombok.*;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@SuperBuilder
public class SnackOrderResponse extends OrderResponse{
    private String snack;
    private String packing;

    private Snack snackType;
    private Packing packingType;
}
