package com.example.demo.service.strategy;

import com.example.demo.service.strategy.dto.OllamaRequest;

public interface AiStrategy {
    Object doOperation(OllamaRequest request);
    AiMode getType();
}
