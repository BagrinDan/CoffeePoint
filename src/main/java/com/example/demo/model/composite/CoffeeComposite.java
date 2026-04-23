package com.example.demo.model.composite;

import com.example.demo.model.decorator.coffee.Beverage;
import lombok.Getter;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Component
@SessionScope
public class CoffeeComposite implements OrderComponent{

    private final List<OrderComponent> items;

    public CoffeeComposite(){
        this.items = new ArrayList<>();
    }

    public void add(OrderComponent component) {
        if (component != null) {
            items.add(component);
        }
    }

    public void remove(OrderComponent component){
        items.remove(component);
    }

    @Override
    public String getDescription() {
        return items.stream()
                .filter(Objects::nonNull)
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
