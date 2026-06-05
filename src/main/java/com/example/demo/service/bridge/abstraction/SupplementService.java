package com.example.demo.service.bridge.abstraction;

import com.example.demo.model.dto.Request.service_request.SupplementOrderRequest;
import com.example.demo.service.bridge.implementator.Implementer;
import lombok.Setter;

/*
    [Abstraction]
*/

@Setter
public abstract class SupplementService {
    protected Implementer implementer;

    public abstract double make();
}
