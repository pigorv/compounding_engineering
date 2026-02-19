package com.demo.compounding.service;

import com.demo.compounding.dto.OrderItemDTO;
import com.demo.compounding.model.OrderItem;

import java.util.List;

public interface OrderItemService {

    List<OrderItem> getItemsByOrderId(Long orderId);

    List<OrderItem> getAllItems();

    OrderItem getItemById(Long id);

    OrderItem addItem(OrderItemDTO dto);

    OrderItem updateItem(Long id, OrderItemDTO dto);

    void deleteItem(Long id);
}
