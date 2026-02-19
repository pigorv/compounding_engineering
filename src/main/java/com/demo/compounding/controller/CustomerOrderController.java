package com.demo.compounding.controller;

import com.demo.compounding.dto.OrderDTO;
import com.demo.compounding.dto.OrderResponse;
import com.demo.compounding.model.CustomerOrder;
import com.demo.compounding.service.CustomerOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class CustomerOrderController {

    @Autowired
    private CustomerOrderService orderService;

    @GetMapping
    public OrderResponse<List<CustomerOrder>> listOrders() {
        return orderService.listOrders();
    }

    @GetMapping("/{id}")
    public OrderResponse<CustomerOrder> getOrder(@PathVariable Long id) {
        return orderService.getOrder(id);
    }

    @GetMapping("/customer/{customerId}")
    public OrderResponse<List<CustomerOrder>> listByCustomer(@PathVariable Long customerId) {
        return orderService.listOrdersByCustomer(customerId);
    }

    @PostMapping
    public OrderResponse<CustomerOrder> placeOrder(@RequestBody OrderDTO dto) {
        return orderService.placeOrder(dto);
    }

    @PutMapping("/{id}")
    public OrderResponse<CustomerOrder> updateOrder(@PathVariable Long id, @RequestBody OrderDTO dto) {
        return orderService.updateOrder(id, dto);
    }

    @DeleteMapping("/{id}")
    public OrderResponse<CustomerOrder> cancelOrder(@PathVariable Long id) {
        return orderService.cancelOrder(id);
    }
}
