package com.example.demo.strategy.curente_str;

import com.example.demo.strategy.AiMode;
import com.example.demo.strategy.AiStrategy;
import com.example.demo.strategy.dto.OllamaRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class ManualResponse implements AiStrategy {
    private final RestTemplate restTemplate;
    private final String OLLAMA_URL;

    public ManualResponse(RestTemplate restTemplate){
        this.OLLAMA_URL = "http://localhost:11434/api/generate";
        this.restTemplate = restTemplate;
    }

    @Override
    public Object doOperation(OllamaRequest request) {
        // Формируем тело запроса для Ollama
        Map<String, Object> payload = new HashMap<>();
        payload.put("model", "ministral-3:3b");
        payload.put("prompt", request.getUserInput());
        payload.put("stream", false);

        try {
            var response = restTemplate.postForObject(OLLAMA_URL, payload, Map.class);

            if (response != null && response.containsKey("response")) {
                return response.get("response");
            }
        } catch (Exception e) {
            System.err.println("Ошибка при обращении к Ollama: " + e.getMessage());
            return "Ошибка связи с локальной моделью.";
        }

        return "Модель не вернула ответ.";
    }

    @Override
    public AiMode getType() {
        return AiMode.MANUAL;
    }
}
