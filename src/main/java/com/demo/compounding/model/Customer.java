package com.demo.compounding.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private String address;

    private Boolean active;

    // stored as String because date parsing is tricky
    private String registeredDate;

    // helper method to get full name
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // check if customer is VIP based on email domain
    public boolean isVip() {
        if (email != null && email.contains("@")) {
            String domain = email.substring(email.indexOf("@") + 1);
            if (domain.equals("company.com") || domain.equals("vip.com")) {
                return true;
            }
        }
        return false;
    }
}
