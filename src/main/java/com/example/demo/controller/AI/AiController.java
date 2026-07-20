package com.example.demo.controller.AI;

import com.example.demo.service.strategy.ContextAI;
import com.example.demo.service.strategy.dto.OllamaRequest;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/private")
@AllArgsConstructor
public class AiController {
    private final ContextAI contextAI;

    @PostMapping("/ask")
    public String answer(@RequestBody OllamaRequest request){
        Object object = contextAI.answer(request);
        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!" + object.toString());
        return object.toString();
    }
}
