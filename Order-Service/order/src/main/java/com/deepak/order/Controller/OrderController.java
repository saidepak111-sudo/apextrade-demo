package com.deepak.order.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deepak.order.Service.OrderService;
import com.deepak.order.dto.OrderDto;
import com.deepak.order.model.orderEntity;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<OrderDto>> getAllOrders() {
        return new ResponseEntity<>(orderService.findAllOrders(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<orderEntity> createPendingOrder(@RequestBody OrderDto orderDto) {
        orderEntity pendingOrder = orderService.saveNewPendingOrder(orderDto);
        return new ResponseEntity<>(pendingOrder, HttpStatus.CREATED);
    }

    @PutMapping("/{orderId}")
    public ResponseEntity<Long> modifyOrder(
            @PathVariable Long orderId, 
            @RequestBody OrderDto updatedOrderDto) {
        
        Long modifiedId = orderService.updateOrder(orderId, updatedOrderDto);
        return ResponseEntity.ok(modifiedId);
    }


    @DeleteMapping("/{orderId}")
    public ResponseEntity<String> cancelOrder(@PathVariable Long orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.ok("Order with ID " + orderId + " has been successfully cancelled.");
    }
}