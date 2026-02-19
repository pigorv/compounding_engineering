package com.demo.compounding.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

// This is the Review entity for product reviews
@Data
@Entity
@Table(name = "reviews") // maps to the reviews table
public class Review {

    // primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // the product being reviewed
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    // the customer who wrote the review
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // rating from 1-5
    private Integer rating;

    // review title
    private String title;

    // review comment body
    @Column(length = 2000)
    private String comment;

    // whether the review is verified purchase
    private Boolean verified;

    // when the review was created
    private LocalDateTime createdAt;
}
