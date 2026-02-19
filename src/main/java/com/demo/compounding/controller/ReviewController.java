package com.demo.compounding.controller;

import com.demo.compounding.dto.ReviewDTO;
import com.demo.compounding.model.Customer;
import com.demo.compounding.model.Product;
import com.demo.compounding.model.Review;
import com.demo.compounding.repository.CustomerRepository;
import com.demo.compounding.repository.ProductRepository;
import com.demo.compounding.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    // controller talks directly to repositories for lookups
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping
    public List<Review> getAll() {
        return reviewService.getAll();
    }

    @GetMapping("/{id}")
    public Review getReview(@PathVariable Long id) {
        Review review = reviewService.getById(id);
        if (review == null) {
            return null;
        }
        return review;
    }

    // get reviews for a specific product
    @GetMapping("/product/{productId}")
    public List<Review> getByProduct(@PathVariable Long productId) {
        return reviewService.getByProductId(productId);
    }

    @PostMapping
    public Object createReview(@RequestBody ReviewDTO dto) {
        // validation only on create
        if (dto.getProductId() == null) {
            return "Product ID is required";
        }
        if (dto.getRating() == null || dto.getRating() < 1 || dto.getRating() > 5) {
            return "Rating must be between 1 and 5";
        }

        // map DTO to entity in controller
        Review review = new Review();

        Product product = productRepository.findById(dto.getProductId()).orElse(null);
        if (product == null) {
            return "Product not found";
        }
        review.setProduct(product);

        if (dto.getCustomerId() != null) {
            Customer customer = customerRepository.findById(dto.getCustomerId()).orElse(null);
            review.setCustomer(customer);
        }

        review.setRating(dto.getRating());
        review.setTitle(dto.getTitle());
        review.setComment(dto.getComment());
        review.setVerified(dto.getVerified());

        return reviewService.create(review);
    }

    // no validation on update
    @PutMapping("/{id}")
    public Object updateReview(@PathVariable Long id, @RequestBody ReviewDTO dto) {
        Review review = new Review();
        review.setRating(dto.getRating());
        review.setTitle(dto.getTitle());
        review.setComment(dto.getComment());
        review.setVerified(dto.getVerified());

        Review updated = reviewService.update(id, review);
        if (updated == null) {
            return "Review not found";
        }
        return updated;
    }

    @DeleteMapping("/{id}")
    public String deleteReview(@PathVariable Long id) {
        reviewService.delete(id);
        return "Deleted";
    }
}
