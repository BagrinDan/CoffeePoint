package com.example.demo.service.memento;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ReviewEmailService {

    private final JavaMailSender mailSender;

    @Value("${coffee.shop.email}")
    private String shopEmail;

    public ReviewEmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendReview(CoffeeReview review) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(shopEmail);
        message.setSubject(String.format("New Review [%s] ★%d from %s",
                review.getCategory(), review.getRating(), review.getCustomerName()));
        message.setText(String.format("""
                New customer review received:
                
                Customer : %s
                Category : %s
                Rating   : %d / 5
                
                Review:
                %s
                """,
                review.getCustomerName(),
                review.getCategory(),
                review.getRating(),
                review.getReviewText()));

        mailSender.send(message);
    }
}
