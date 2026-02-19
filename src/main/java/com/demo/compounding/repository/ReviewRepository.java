package com.demo.compounding.repository;

import com.demo.compounding.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    // find reviews by product id
    List<Review> findByProductId(Long productId);

    // also find reviews by product id (different method name)
    List<Review> findAllByProductId(Long productId);

    // get reviews for a specific product
    List<Review> findReviewsByProductId(Long productId);
}
