package com.demo.compounding.controller;

import com.demo.compounding.dto.OrderItemDTO;
import com.demo.compounding.model.OrderItem;
import com.demo.compounding.service.OrderItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @GetMapping
    public ResponseEntity<List<OrderItem>> getItems() {
        return ResponseEntity.ok(orderItemService.getAllItems());
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderItem>> getItemsByOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderItemService.getItemsByOrderId(orderId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> getItem(@PathVariable Long id) {
        OrderItem item = orderItemService.getItemById(id);
        if (item == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(item);
    }

    @PostMapping
    public ResponseEntity<OrderItem> addItem(@RequestBody OrderItemDTO dto) {
        return ResponseEntity.ok(orderItemService.addItem(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderItem> updateItem(@PathVariable Long id, @RequestBody OrderItemDTO dto) {
        OrderItem item = orderItemService.updateItem(id, dto);
        if (item == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        orderItemService.deleteItem(id);
        return ResponseEntity.ok().build();
    }
}
