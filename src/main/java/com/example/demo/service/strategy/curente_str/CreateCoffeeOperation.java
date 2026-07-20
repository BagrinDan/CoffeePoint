package com.example.demo.service.strategy.curente_str;

import com.example.demo.model.composite.CoffeeComposite;
import com.example.demo.model.dto.Request.service_request.CoffeeOrderRequest;
import com.example.demo.model.dto.Response.order_response.CoffeeOrderResponse;
import com.example.demo.service.factory.CoffeeService;
import com.example.demo.service.strategy.AiMode;
import com.example.demo.service.strategy.AiStrategy;
import com.example.demo.service.strategy.dto.OllamaRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class CreateCoffeeOperation implements AiStrategy {
    private final RestTemplate restTemplate;
    private final String OLLAMA_URL = "http://localhost:11434/api/generate";
    private final ObjectMapper objectMapper;
    private final CoffeeService coffeeService;
    private final CoffeeComposite coffeeComposite; // ← добавить

    public CreateCoffeeOperation(RestTemplate restTemplate,
                                 ObjectMapper objectMapper,
                                 CoffeeService coffeeService,
                                 CoffeeComposite coffeeComposite) { // ← добавить
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
        this.coffeeService = coffeeService;
        this.coffeeComposite = coffeeComposite; // ← добавить
    }

    @Override
    public Object doOperation(OllamaRequest request) {
        String systemInstruction = """
            You are a coffee shop assistant. Analyze user input and return ONLY a JSON object.
            Allowed CoffeeEnums: ESPRESSO, LATTE, AMERICANO.
            Allowed CondimentEnums: MILK, SUGAR.
            JSON Format:
            {
              "coffeeType": "ENUM_VALUE",
              "condimentEnum": ["ENUM_VALUE1", "ENUM_VALUE2"]
            }
            Do not include any text other than raw JSON.
            """;

        Map<String, Object> payload = new HashMap<>();
        payload.put("model", "ministral-3:3b");
        payload.put("prompt", systemInstruction + "\nUser message: " + request.getUserInput());
        payload.put("stream", false);

        try {
            var response = restTemplate.postForObject(OLLAMA_URL, payload, Map.class);
            if (response != null && response.containsKey("response")) {
                String jsonResponse = (String) response.get("response");
                String cleanJson = cleanJsonResponse(jsonResponse);

                CoffeeOrderRequest orderRequest = objectMapper.readValue(cleanJson, CoffeeOrderRequest.class);
                CoffeeOrderResponse coffeeResponse = coffeeService.order(orderRequest);

                coffeeComposite.add(coffeeResponse.getBeverage());

                String condiments = (orderRequest.getCondimentEnum() == null
                        || orderRequest.getCondimentEnum().isEmpty())
                        ? ""
                        : " | Condiments: " + orderRequest.getCondimentEnum();

                return String.format("Coffee is ready: %s. Price: %s. Condiments: %s",
                        coffeeResponse.getBeverage().toString(),
                        coffeeResponse.getPrice(),
                        (orderRequest.getCondimentEnum() == null || orderRequest.getCondimentEnum().isEmpty())
                                ? "none"
                                : orderRequest.getCondimentEnum()
                );
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return "Error.";
    }


    private String cleanJsonResponse(String rawResponse) {
        if (rawResponse == null) return "{}";

        String cleaned = rawResponse.trim();
        if (cleaned.startsWith("```")) {
            cleaned = cleaned.replaceAll("^```(?:json)?", "").replaceAll("```$", "");
        }
        return cleaned.trim();
    }

    @Override
    public AiMode getType() {
        return AiMode.CREATE;
    }
}
