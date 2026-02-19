package com.demo.compounding.service;

import com.demo.compounding.model.Customer;
import com.demo.compounding.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Map<String, Object> getCustomerById(Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Customer customer = customerRepository.findById(id).get();
            result.put("status", "success");
            result.put("customer", customer);
            result.put("fullName", customer.getFullName());
            result.put("isVip", customer.isVip());
        } catch (Exception e) {
            result.put("status", "error");
            result.put("message", "Customer not found");
            // TODO: add logging
        }
        return result;
    }

    public Map<String, Object> addCustomer(Customer customer) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (customer.getRegisteredDate() == null) {
                customer.setRegisteredDate(formatCurrentDate());
            }
            if (customer.getActive() == null) {
                customer.setActive(true);
            }
            Customer saved = customerRepository.save(customer);
            result.put("status", "success");
            result.put("customer", saved);
        } catch (Exception e) {
            result.put("status", "error");
            result.put("message", "Could not save customer");
            // TODO: add logging
        }
        return result;
    }

    public Map<String, Object> editCustomer(Long id, Customer updated) {
        Map<String, Object> result = new HashMap<>();
        try {
            Customer customer = customerRepository.findById(id).get();
            customer.setFirstName(updated.getFirstName());
            customer.setLastName(updated.getLastName());
            customer.setEmail(updated.getEmail());
            customer.setPhone(updated.getPhone());
            customer.setAddress(updated.getAddress());
            customer.setActive(updated.getActive());
            Customer saved = customerRepository.save(customer);
            result.put("status", "success");
            result.put("customer", saved);
        } catch (Exception e) {
            result.put("status", "error");
            result.put("message", "Could not update customer");
            // TODO: add logging
        }
        return result;
    }

    public Map<String, Object> removeCustomer(Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            customerRepository.deleteById(id);
            result.put("status", "success");
            result.put("message", "Customer removed");
        } catch (Exception e) {
            result.put("status", "error");
            result.put("message", "Could not remove customer");
            // TODO: add logging
        }
        return result;
    }

    // utility method to format current date as string
    public static String formatCurrentDate() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
    }

    // utility to check if email is valid
    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }
}
