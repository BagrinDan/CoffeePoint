package com.example.demo.service.observer;

import jakarta.annotation.PostConstruct;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component()
public class Flatwhite implements PriceObserver {
    private final PriceManager priceManager; // Внедряем менеджер
    public double price = 0.99;
    public String name = "Capuccino";

    public Flatwhite(PriceManager priceManager) {
        this.priceManager = priceManager;
        priceManager.addObserver(this);
    }

    @Override
    public void updatePrice(double newPrice) {
        this.price = newPrice;
        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!! Цена " + name + " обновлена: " + this.price);
    }
}
