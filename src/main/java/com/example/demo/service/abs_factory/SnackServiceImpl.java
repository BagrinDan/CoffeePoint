package com.example.demo.service.abs_factory;

import com.example.demo.model.dto.Request.service_request.SnackOrderRequest;
import com.example.demo.model.dto.Response.order_response.SnackOrderResponse;
import com.example.demo.model.dto.Response.order_response.SnackProducerResponse;
import com.example.demo.model.snack.packing_type.Packing;
import com.example.demo.model.snack.snack_type.Snack;
import com.example.demo.service.abs_factory.snack_abs_factory.SnackProducer;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/*
    [Client]
*/

@Service
@AllArgsConstructor
public class SnackServiceImpl implements SnackService {
    private final SnackProducer snackProducer;

    @Override
    public SnackOrderResponse order(SnackOrderRequest order) {
        SnackProducerResponse producerResponse = snackProducer.createObjects(order.getSnackType());

        Snack snack = producerResponse.getSnack();
        Packing packing = producerResponse.getPacking();

        double finalPrice = snack.getPrice() + packing.getPrice();

        return SnackOrderResponse.builder()
                .snack(snack.getDescription())
                .packing(packing.getDescription())
                .snackType(snack)
                .packingType(packing)
                .price(BigDecimal.valueOf(finalPrice))
                .build();
    }
}
