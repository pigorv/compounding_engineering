package com.demo.compounding.event;

import com.demo.compounding.model.Review;
import org.springframework.context.ApplicationEvent;

public class ReviewCreatedEvent extends ApplicationEvent {

    private final Review review;

    public ReviewCreatedEvent(Object source, Review review) {
        super(source);
        this.review = review;
    }

    public Review getReview() {
        return review;
    }
}
