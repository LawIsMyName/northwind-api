package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.exception.InvalidOrderException;
import com.pluralsight.northwindapi.model.Order;
import com.pluralsight.northwindapi.model.OrderDetail;
import com.pluralsight.northwindapi.model.OrderRequest;
import com.pluralsight.northwindapi.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable int id) {
        Optional<Order> order = orderService.getOrderById(id);

        return order.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Order>> getOrdersByCustomerId(@PathVariable String customerId) {
        List<Order> orders = orderService.getOrdersByCustomerId(customerId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Order>> getOrdersByEmployeeId(@PathVariable int employeeId) {
        List<Order> orders = orderService.getOrdersByEmployeeId(employeeId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<List<OrderDetail>> getOrderDetails(@PathVariable int id) {

        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }

        List<OrderDetail> orderDetails = orderService.getOrderDetails(id);
        return ResponseEntity.ok(orderDetails);
    }

    @PostMapping
    public ResponseEntity<Order> addOrder(@RequestBody Order order) {
        Order newOrder = orderService.addOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(newOrder);
    }

    @PostMapping("/with-details")
    public ResponseEntity<Order> addOrderWithDetails(@RequestBody OrderRequest request) {

        try {
            Order savedOrder = orderService.addOrderWithDetails(request);

            return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);

        } catch (InvalidOrderException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable int id, @RequestBody Order order) {

        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }

        Order updatedOrder = orderService.updateOrder(id, order);
        return ResponseEntity.ok(updatedOrder);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable int id) {

        if (!orderService.orderExists(id)) {
            return ResponseEntity.notFound().build();
        }

        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}
