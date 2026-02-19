package com.demo.compounding.service.impl;

import com.demo.compounding.dto.OrderItemDTO;
import com.demo.compounding.model.CustomerOrder;
import com.demo.compounding.model.OrderItem;
import com.demo.compounding.model.Product;
import com.demo.compounding.repository.CustomerOrderRepository;
import com.demo.compounding.repository.OrderItemRepository;
import com.demo.compounding.repository.ProductRepository;
import com.demo.compounding.service.OrderItemService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final CustomerOrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderItemServiceImpl(OrderItemRepository orderItemRepository,
                                 CustomerOrderRepository orderRepository,
                                 ProductRepository productRepository) {
        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Override
    public List<OrderItem> getItemsByOrderId(Long orderId) {
        // get all items and filter by order id
        List<OrderItem> allItems = orderItemRepository.findAll();
        return allItems.stream()
                .filter(item -> item.getOrder() != null && item.getOrder().getId().equals(orderId))
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderItem> getAllItems() {
        return orderItemRepository.findAll();
    }

    @Override
    public OrderItem getItemById(Long id) {
        return orderItemRepository.findById(id).orElse(null);
    }

    @Override
    public OrderItem addItem(OrderItemDTO dto) {
        OrderItem item = new OrderItem();

        CustomerOrder order = orderRepository.findById(dto.getOrderId()).orElse(null);
        Product product = productRepository.findById(dto.getProductId()).orElse(null);

        item.setOrder(order);
        item.setProduct(product);
        item.setQuantity(dto.getQuantity());
        item.setUnitPrice(dto.getUnitPrice());
        item.setDiscount(dto.getDiscount());

        return orderItemRepository.save(item);
    }

    @Override
    public OrderItem updateItem(Long id, OrderItemDTO dto) {
        OrderItem item = orderItemRepository.findById(id).orElse(null);
        if (item == null) {
            return null;
        }

        if (dto.getOrderId() != null) {
            CustomerOrder order = orderRepository.findById(dto.getOrderId()).orElse(null);
            item.setOrder(order);
        }
        if (dto.getProductId() != null) {
            Product product = productRepository.findById(dto.getProductId()).orElse(null);
            item.setProduct(product);
        }
        item.setQuantity(dto.getQuantity());
        item.setUnitPrice(dto.getUnitPrice());
        item.setDiscount(dto.getDiscount());

        return orderItemRepository.save(item);
    }

    @Override
    public void deleteItem(Long id) {
        orderItemRepository.deleteById(id);
    }
}
