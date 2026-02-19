package com.demo.compounding.service;

import com.demo.compounding.dto.OrderDTO;
import com.demo.compounding.dto.OrderResponse;
import com.demo.compounding.mapper.OrderMapper;
import com.demo.compounding.model.CustomerOrder;
import com.demo.compounding.repository.CustomerOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerOrderService {

    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_CONFIRMED = "CONFIRMED";
    public static final String STATUS_SHIPPED = "SHIPPED";
    public static final String STATUS_DELIVERED = "DELIVERED";
    public static final String STATUS_CANCELLED = "CANCELLED";

    @Autowired
    private CustomerOrderRepository orderRepository;

    public OrderResponse<List<CustomerOrder>> listOrders() {
        List<CustomerOrder> orders = orderRepository.findAll();
        return OrderResponse.ok(orders);
    }

    public OrderResponse<CustomerOrder> getOrder(Long id) {
        return orderRepository.findById(id)
                .map(order -> OrderResponse.ok(order))
                .orElse(OrderResponse.fail("Order not found"));
    }

    public OrderResponse<List<CustomerOrder>> listOrdersByCustomer(Long customerId) {
        List<CustomerOrder> orders = orderRepository.findByCustomerId(customerId);
        return OrderResponse.ok(orders, "Found " + orders.size() + " orders");
    }

    public OrderResponse<CustomerOrder> placeOrder(OrderDTO dto) {
        if (dto.getCustomerId() == null) {
            return OrderResponse.fail("Customer ID is required");
        }
        CustomerOrder order = OrderMapper.toEntity(dto);
        if (order.getStatus() == null) {
            order.setStatus("PENDING");
        }
        CustomerOrder saved = orderRepository.save(order);
        return OrderResponse.ok(saved, "Order placed successfully");
    }

    public OrderResponse<CustomerOrder> updateOrder(Long id, OrderDTO dto) {
        return orderRepository.findById(id)
                .map(order -> {
                    order.setCustomerId(dto.getCustomerId());
                    order.setStatus(dto.getStatus());
                    order.setTotalAmount(dto.getTotalAmount());
                    order.setNotes(dto.getNotes());
                    return OrderResponse.ok(orderRepository.save(order));
                })
                .orElse(OrderResponse.fail("Order not found"));
    }

    public OrderResponse<CustomerOrder> cancelOrder(Long id) {
        return orderRepository.findById(id)
                .map(order -> {
                    order.setStatus(STATUS_CANCELLED);
                    return OrderResponse.ok(orderRepository.save(order), "Order cancelled");
                })
                .orElse(OrderResponse.fail("Order not found"));
    }
}
