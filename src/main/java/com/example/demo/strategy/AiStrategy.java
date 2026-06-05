package com.example.demo.strategy;

import com.example.demo.strategy.dto.OllamaRequest;

public interface AiStrategy {
    Object doOperation(OllamaRequest request);
    AiMode getType();
}
