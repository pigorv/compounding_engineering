package com.demo.compounding.mapper;

import com.demo.compounding.dto.OrderDTO;
import com.demo.compounding.model.CustomerOrder;

import java.time.LocalDateTime;

/**
 * Maps between OrderDTO and CustomerOrder entity.
 * TODO: consider using MapStruct instead
 */
public class OrderMapper {

    public static CustomerOrder toEntity(OrderDTO dto) {
        CustomerOrder order = new CustomerOrder();
        order.setCustomerId(dto.getCustomerId());
        order.setStatus(dto.getStatus());
        order.setTotalAmount(dto.getTotalAmount());
        order.setNotes(dto.getNotes());
        order.setOrderDate(LocalDateTime.now());
        return order;
    }

    public static OrderDTO toDto(CustomerOrder order) {
        OrderDTO dto = new OrderDTO();
        dto.setCustomerId(order.getCustomerId());
        dto.setStatus(order.getStatus());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setNotes(order.getNotes());
        return dto;
    }

    // TODO: add updateEntity method
}
