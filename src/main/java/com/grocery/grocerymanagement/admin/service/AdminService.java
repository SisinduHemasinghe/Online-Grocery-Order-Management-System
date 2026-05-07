package com.grocery.grocerymanagement.admin.service;

import com.grocery.grocerymanagement.order.model.Order;
import com.grocery.grocerymanagement.order.repository.OrderRepository;
import com.grocery.grocerymanagement.payment.model.Payment;
import com.grocery.grocerymanagement.payment.repository.PaymentRepository;
import com.grocery.grocerymanagement.product.model.Product;
import com.grocery.grocerymanagement.product.repository.ProductRepository;
import com.grocery.grocerymanagement.user.model.User;
import com.grocery.grocerymanagement.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        stats.put("totalUsers", userRepository.count());
        stats.put("totalProducts", productRepository.count());
        stats.put("totalOrders", orderRepository.count());

        double totalRevenue = paymentRepository.findAll()
                .stream()
                .filter(p -> p.getStatus() == Payment.PaymentStatus.COMPLETED)
                .mapToDouble(Payment::getAmount)
                .sum();
        stats.put("totalRevenue", totalRevenue);

        long pendingOrders = orderRepository.findAll()
                .stream()
                .filter(o -> o.getStatus() == Order.OrderStatus.PENDING)
                .count();
        stats.put("pendingOrders", pendingOrders);

        return stats;
    }

    public Order updateOrderStatus(Long orderId, Order.OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
}