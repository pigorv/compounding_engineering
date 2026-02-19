package com.demo.compounding.service;

import com.demo.compounding.event.ReviewCreatedEvent;
import com.demo.compounding.model.Review;
import com.demo.compounding.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    public List<Review> getAll() {
        return reviewRepository.findAll();
    }

    public Review getById(Long id) {
        return reviewRepository.findById(id).orElse(null);
    }

    // get reviews for a product
    public List<Review> getByProductId(Long productId) {
        return reviewRepository.findByProductId(productId);
    }

    public Review create(Review review) {
        review.setCreatedAt(LocalDateTime.now());
        Review saved = reviewRepository.save(review);

        // fire event
        eventPublisher.publishEvent(new ReviewCreatedEvent(this, saved));

        return saved;
    }

    public Review update(Long id, Review updated) {
        Review review = reviewRepository.findById(id).orElse(null);
        if (review == null) {
            return null;
        }
        review.setRating(updated.getRating());
        review.setTitle(updated.getTitle());
        review.setComment(updated.getComment());
        review.setVerified(updated.getVerified());
        return reviewRepository.save(review);
    }

    public void delete(Long id) {
        reviewRepository.deleteById(id);
    }
}
