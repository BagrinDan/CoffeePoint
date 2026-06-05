package com.example.demo.strategy;

import com.example.demo.strategy.dto.OllamaRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ContextAI {
    private final Map<AiMode, AiStrategy> strategies;

    public ContextAI(List<AiStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(AiStrategy::getType, s -> s));
    }

    public Object answer(OllamaRequest request) {
        String input = request.getUserInput().toLowerCase();

        AiMode type = input.contains("create") ? AiMode.CREATE : AiMode.MANUAL;

        AiStrategy strategy = strategies.get(type);

        if (strategy == null) {
            throw new RuntimeException("No strategy for type: " + type);
        }

        return strategy.doOperation(request);
    }
}
