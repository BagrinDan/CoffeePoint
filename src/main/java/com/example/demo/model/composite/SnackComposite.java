package com.example.demo.model.composite;

import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Getter
public class SnackComposite implements OrderComponent{

    private final List<OrderComponent> items;

    public SnackComposite(){
        this.items = new ArrayList<>();
    }

    public void add(OrderComponent component){
        this.items.add(component);
    }

    public void remove(OrderComponent component){
        this.items.remove(component);
    }


    @Override
    public String getDescription() {
        return items.stream()
                .map(OrderComponent::getDescription)
                .reduce("Order bundle:\n", (a, b) -> a + "- " + b + "\n");
    }

    @Override
    public double getPrice() {
        return items.stream()
                .filter(java.util.Objects::nonNull)
                .mapToDouble(OrderComponent::getPrice)
                .sum();
    }
}
