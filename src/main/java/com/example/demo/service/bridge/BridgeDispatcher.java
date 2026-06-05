package com.example.demo.service.bridge;

import com.example.demo.model.dto.Request.service_request.SupplementOrderRequest;
import com.example.demo.service.bridge.abstraction.SupplementService;
import com.example.demo.service.bridge.implementator.Implementer;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@AllArgsConstructor
public class BridgeDispatcher {
    private final Map<String, SupplementService> supplementServices;
    private final Map<String, Implementer> implementers;

    public double dispatchOrder(SupplementOrderRequest request) {
        if (request.getType() == null || request.getImplementor() == null) {
            throw new IllegalArgumentException("Request fields cannot be null");
        }

        String productKey = request.getType().name();

        String makerKey = request.getImplementor().name();

        SupplementService service = supplementServices.get(productKey);
        Implementer implementer = implementers.get(makerKey);

        if (service == null || implementer == null) {
            throw new IllegalArgumentException("Invalid product or maker type. Looked for: "
                    + productKey + " and " + makerKey);
        }

        service.setImplementer(implementer);

        return service.make();
    }
}