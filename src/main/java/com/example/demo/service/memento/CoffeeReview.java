package com.example.demo.service.memento;


import lombok.Getter;
import lombok.Setter;

/*
    Originator
*/


@Getter
@Setter
public class CoffeeReview {
    private String customerName;
    private String reviewText;
    private int rating;
    private String category;

    public CoffeeReview(String customerName, String reviewText, int rating, String category) {
        this.customerName = customerName;
        this.reviewText = reviewText;
        this.rating = rating;
        this.category = category;
    }

    public CoffeeReviewMemento save() {
        return new CoffeeReviewMemento(this.customerName, this.reviewText, this.rating, this.category);
    }

    public void restore(CoffeeReviewMemento memento) {
        if (memento != null) {
            this.customerName = memento.getCustomerName();
            this.reviewText = memento.getReviewText();
            this.rating = memento.getRating();
            this.category = memento.getCategory();
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] %s ★%d — %s", category, customerName, rating, reviewText);
    }
}