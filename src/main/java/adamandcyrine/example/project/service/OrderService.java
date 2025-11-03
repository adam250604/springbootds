package adamandcyrine.example.project.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import adamandcyrine.example.project.model.Order;
import adamandcyrine.example.project.model.OrderItem;
import adamandcyrine.example.project.model.Product;
import adamandcyrine.example.project.model.Customer;
import adamandcyrine.example.project.repository.OrderRepository;
import adamandcyrine.example.project.repository.OrderItemRepository;
import adamandcyrine.example.project.repository.ProductRepository;
import adamandcyrine.example.project.repository.CustomerRepository;
import adamandcyrine.example.project.exception.ResourceNotFoundException;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository, ProductRepository productRepository, CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    public Page<Order> findAll(Pageable pageable) { return orderRepository.findAll(pageable); }

    public Order findById(Long id) { return orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id)); }

    public Order create(Order order) {
        // attach managed Customer
        if (order.getCustomer() != null && order.getCustomer().getId() != null) {
            Customer c = customerRepository.findById(order.getCustomer().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + order.getCustomer().getId()));
            order.setCustomer(c);
        }

        // set priceAtOrder, decrease stock, attach managed Product, and back-reference Order
        for (OrderItem it : order.getItems()) {
            Product p = productRepository.findById(it.getProduct().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + it.getProduct().getId()));
            it.setPriceAtOrder(p.getPrice());
            p.setStock(Math.max(0, p.getStock() - it.getQuantity()));
            it.setProduct(p); // ensure response contains full product fields
            it.setOrder(order);
        }

        return orderRepository.save(order);
    }

    public void delete(Long id) { orderRepository.deleteById(id); }
}
