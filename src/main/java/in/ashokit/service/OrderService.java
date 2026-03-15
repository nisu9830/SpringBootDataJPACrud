package in.ashokit.service;

import in.ashokit.entiy.Order;
import in.ashokit.entiy.OrderStatus;
import in.ashokit.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Order save(Order order) {
        return orderRepository.save(order);
    }

    public Order findById(Long id) {
        return orderRepository.findById(id).get();
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public void deleteById(Long id) {
        orderRepository.deleteById(id);
    }

    public List<Order> findByCustomerId(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Object[]> fetchAllOrders() {
        return orderRepository.fetchAllOrders();
    }

    public List<Order> fetchOrdersByOrderStatus(String orderStatus) {
        return orderRepository.fetchOrdersByStatus(orderStatus);
    }

    public List<Order> fetchAllByDatePurchased(LocalDate datePurchased) {
        return orderRepository.fetchAllByDatePurchased(datePurchased);
    }

    public List<Order> getAll(Long customerId) {
        return orderRepository.getAll(customerId);
    }
}