package com.demo.compounding.dto;

import lombok.Data;

@Data
public class ReviewDTO {

    private Long productId;
    private Long customerId;
    private Integer rating;
    private String title;
    private String comment;
    private Boolean verified;
}
