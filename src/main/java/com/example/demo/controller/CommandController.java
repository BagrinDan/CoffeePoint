package com.example.demo.controller;


import com.example.demo.model.dto.Request.service_request.CoffeeOrderRequest;
import com.example.demo.model.dto.Response.order_response.CoffeeOrderResponse;
import com.example.demo.service.command.CoffeeOrderService;
import lombok.AllArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/private")
@Controller // Оставляем обычный контроллер
@AllArgsConstructor
public class CommandController {
    private final CoffeeOrderService coffeeOrderService;

    @GetMapping("/coffee_command")
    public String getList(){
        return "private/coffee_command";
    }

    @PostMapping("/order")
    @ResponseBody
    public ResponseEntity<CoffeeOrderResponse> orderCoffee(@RequestBody CoffeeOrderRequest request) {
        CoffeeOrderResponse response = coffeeOrderService.processOrder(request);
        return ResponseEntity.ok(response);
    }
}
