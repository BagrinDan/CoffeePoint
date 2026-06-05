package com.example.demo.service.memento;

// model/CoffeeOrderMemento.java

import lombok.Getter;

import java.util.List;


// MEMENTO

@Getter
public class CoffeeReviewMemento {
    private final String customerName;
    private final String reviewText;
    private final int rating;
    private final String category;

    public CoffeeReviewMemento(String customerName, String reviewText, int rating, String category) {
        this.customerName = customerName;
        this.reviewText = reviewText;
        this.rating = rating;
        this.category = category;
    }
}
