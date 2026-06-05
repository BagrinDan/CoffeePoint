package com.example.demo.service.chain_of_resp;

import lombok.Data;

@Data
public class CoffeeOrder {
    private String type;
    private boolean isPaid;
    private boolean isReady;
}
