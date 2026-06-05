package com.example.demo.service.observer;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component()
public class Capuccino implements PriceObserver {
    private final PriceManager priceManager; // Внедряем менеджер
    public double price = 0.99;
    public String name = "Capuccino";

    public Capuccino(PriceManager priceManager) {
        this.priceManager = priceManager;
    }

    @Override
    public void updatePrice(double newPrice) {
        this.price = newPrice;
        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!! Цена " + name + " обновлена: " + this.price);
    }
}

