package com.demo.compounding.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ReviewEventListener {

    @EventListener
    public void handleReviewCreated(ReviewCreatedEvent event) {
        // TODO: send notification email to product owner
        System.out.println("New review created for product: " + event.getReview().getProduct().getName());
        System.out.println("Rating: " + event.getReview().getRating());
    }
}
