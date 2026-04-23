package com.example.demo.model.decorator.coffee;

@FunctionalInterface
public interface PrototypeSupplier {
    Beverage get();
}