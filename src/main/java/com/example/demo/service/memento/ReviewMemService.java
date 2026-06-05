package com.example.demo.service.memento;


import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ReviewMemService {

    private final Map<String, CoffeeReview> reviews = new ConcurrentHashMap<>();
    private final Map<String, ReviewCaretaker> caretakers = new ConcurrentHashMap<>();
    private final ReviewEmailService emailService;

    public ReviewMemService(ReviewEmailService emailService) {
        this.emailService = emailService;
    }

    public CoffeeReview createReview(String id, String customerName,
                                     String reviewText, int rating, String category) {

        ReviewCaretaker caretaker = caretakers.computeIfAbsent(id, k -> new ReviewCaretaker());

        CoffeeReview review = reviews.get(id);

        if (review != null) {
            caretaker.save(review);

            review.setCustomerName(customerName);
            review.setReviewText(reviewText);
            review.setRating(rating);
            review.setCategory(category);
        } else {
            review = new CoffeeReview(customerName, reviewText, rating, category);
            reviews.put(id, review);
        }

        return review;
    }

    public CoffeeReview undo(String id) {
        CoffeeReview review = getReview(id);
        ReviewCaretaker caretaker = caretakers.get(id);

        if (caretaker != null) {
            caretaker.undo(review);
        }

        return review;
    }

    public String submit(String id) {
        CoffeeReview review = getReview(id);
        emailService.sendReview(review);

        reviews.remove(id);
        caretakers.remove(id);

        return "Review submitted: " + review;
    }

    public CoffeeReview getReview(String id) {
        CoffeeReview review = reviews.get(id);
        if (review == null) throw new IllegalArgumentException("Review not found: " + id);
        return review;
    }
}