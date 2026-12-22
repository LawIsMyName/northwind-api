package com.pluralsight.northwindapi.service;

import com.pluralsight.northwindapi.exception.InvalidOrderException;
import com.pluralsight.northwindapi.model.*;
import com.pluralsight.northwindapi.repository.OrderDetailRepository;
import com.pluralsight.northwindapi.repository.OrderRepository;
import com.pluralsight.northwindapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {


    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, OrderDetailRepository orderDetailRepository, ProductRepository productRepository ) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.productRepository = productRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(int id) {
        return orderRepository.findById(id);
    }

    public List<OrderDetail> getOrderDetails(int orderId) {
        return orderDetailRepository.findByOrderId(orderId);
    }

    public Order addOrder(Order order) {
        order.setOrderId(null);
        return orderRepository.save(order);
    }

    public Order updateOrder(int id, Order order) {
        order.setOrderId(id);
        return orderRepository.save(order);
    }

    public void deleteOrder(int id) {
        orderRepository.deleteById(id);
    }

    public List<Order> getOrdersByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Order> getOrdersByEmployeeId(int employeeId) {
        return orderRepository.findByEmployeeId(employeeId);
    }

    public boolean orderExists(int id) {
        return orderRepository.existsById(id);
    }

    public Order addOrderWithDetails(OrderRequest request) {

        Order order = new Order();

        order.setCustomerId(request.getCustomerId());
        order.setEmployeeId(request.getEmployeeId());
        order.setOrderDate(LocalDate.now());

        Order savedOrder = orderRepository.save(order);

        for (OrderItem item : request.getItems()) {

            Optional<Product> product = productRepository.findById(item.getProductId());

            if (product.isEmpty()) {
                throw new InvalidOrderException("Product not found: " + item.getProductId());
            }

            OrderDetail orderDetail = new OrderDetail();

            orderDetail.setOrderId(savedOrder.getOrderId());
            orderDetail.setProductId(item.getProductId());
            orderDetail.setUnitPrice(product.get().getUnitPrice());
            orderDetail.setQuantity(item.getQuantity());

            orderDetailRepository.save(orderDetail);
        }

        return savedOrder;
    }
}


