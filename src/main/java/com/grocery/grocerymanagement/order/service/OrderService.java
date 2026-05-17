package com.grocery.grocerymanagement.order.service;

import com.grocery.grocerymanagement.order.model.Order;
import com.grocery.grocerymanagement.order.repository.OrderRepository;
import com.grocery.grocerymanagement.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductService productService;
    private final com.grocery.grocerymanagement.payment.repository.PaymentRepository paymentRepository;

    public Order placeOrder(Order order) {
        Order savedOrder = orderRepository.save(order);
        if (savedOrder.getItems() != null) {
            savedOrder.getItems().forEach(item -> {
                productService.decrementStock(item.getProductId(), item.getQuantity());
            });
        }
        return savedOrder;
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order updateOrderStatus(Long id, Order.OrderStatus status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @org.springframework.transaction.annotation.Transactional
    public void clearAllOrders() {
        paymentRepository.deleteAll();
        orderRepository.deleteAll();
    }
}