package com.example.demo.service.observer;

public interface Subject {
    void addObserver(PriceObserver o);
    void notifyObservers(double newPrice);
}
