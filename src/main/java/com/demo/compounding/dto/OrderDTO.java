package com.demo.compounding.dto;

import lombok.Data;

@Data
public class OrderDTO {

    private Long customerId;
    private String status;
    private Double totalAmount;
    private String notes;
}
