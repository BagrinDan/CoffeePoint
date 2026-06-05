package com.example.demo.service.memento;

// model/OrderCaretaker.java

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

/*
    Caretaker
*/

public class ReviewCaretaker {
    private final Stack<CoffeeReviewMemento> history = new Stack<>();

    public void save(CoffeeReview review) {
        history.push(review.save());
    }

    public void undo(CoffeeReview review) {
        if (history.isEmpty()) return;

        CoffeeReviewMemento previousState = history.pop();
        review.restore(previousState);
    }
}
