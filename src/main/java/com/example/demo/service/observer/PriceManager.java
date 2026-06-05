package com.example.demo.service.observer;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Component
public class PriceManager implements Subject {
    private List<PriceObserver> observers = new ArrayList<>();
    private double currentPrice = 5.0;

    @Override
    public void addObserver(PriceObserver o) {
        observers.add(o);
    }

    public void updatePrice(double newPrice) {
        this.currentPrice = newPrice;
        notifyObservers(newPrice);
    }

    @Override
    public void notifyObservers(double newPrice) {
        for (PriceObserver o : observers) {
            o.updatePrice(newPrice);
        }
    }

}
