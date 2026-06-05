package com.example.demo.service.command;

import com.example.demo.model.dto.Request.service_request.CoffeeOrderRequest;
import com.example.demo.model.dto.Response.order_response.CoffeeOrderResponse;
import com.example.demo.model.enums.coffee_enums.CoffeeEnum;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CoffeeOrderService {

    private final Map<CoffeeEnum, CoffeeCommand> commands;

    public CoffeeOrderService(List<CoffeeCommand> commandList) {
        this.commands = commandList.stream()
                .collect(Collectors.toMap(CoffeeCommand::getCommandName, cmd -> cmd));
    }

    public CoffeeOrderResponse processOrder(CoffeeOrderRequest request) {
        CoffeeCommand command = commands.get(request.getCoffeeType());
        if (command == null) {
            throw new IllegalArgumentException("Тип кофе не поддерживается: " + request.getCoffeeType());
        }
        return command.execute(request);
    }
}
