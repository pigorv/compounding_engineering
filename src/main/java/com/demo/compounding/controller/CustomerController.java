package com.demo.compounding.controller;

import com.demo.compounding.model.Customer;
import com.demo.compounding.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping
    public List<Customer> getCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getCustomer(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    @PostMapping
    public Map<String, Object> addCustomer(@RequestBody Customer customer) {
        return customerService.addCustomer(customer);
    }

    @PutMapping("/{id}")
    public Map<String, Object> editCustomer(@PathVariable Long id, @RequestBody Customer customer) {
        return customerService.editCustomer(id, customer);
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> removeCustomer(@PathVariable Long id) {
        return customerService.removeCustomer(id);
    }
}
