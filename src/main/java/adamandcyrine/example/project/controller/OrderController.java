package adamandcyrine.example.project.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import jakarta.validation.Valid;

import adamandcyrine.example.project.model.Order;
import adamandcyrine.example.project.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @GetMapping
    public Page<Order> all(Pageable pageable) { return orderService.findAll(pageable); }

    @GetMapping("/{id}")
    public Order get(@PathVariable Long id) { return orderService.findById(id); }

    @PostMapping
    public ResponseEntity<Order> create(@Valid @RequestBody Order order) { return ResponseEntity.status(201).body(orderService.create(order)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<java.util.Map<String, String>> delete(@PathVariable Long id) {
        orderService.delete(id);
        return ResponseEntity.ok(java.util.Map.of("message", "Order deleted successfully"));
    }
}
