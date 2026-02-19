package com.demo.compounding.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "customer_orders")
public class CustomerOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // TODO: should probably be a @ManyToOne relationship
    private Long customerId;

    private String status;

    private Double totalAmount;

    private LocalDateTime orderDate;

    private String notes;
}
