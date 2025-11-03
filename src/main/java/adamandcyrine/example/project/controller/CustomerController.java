package adamandcyrine.example.project.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import jakarta.validation.Valid;

import adamandcyrine.example.project.model.Customer;
import adamandcyrine.example.project.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) { this.customerService = customerService; }

    @GetMapping
    public Page<Customer> all(@NonNull Pageable pageable) { return customerService.findAll(pageable); }

    @GetMapping("/list")
    public java.util.List<Customer> allList() { return customerService.findAllList(); }

    @GetMapping("/{id}")
    public Customer get(@PathVariable @NonNull Long id) { return customerService.findById(id); }

    @PostMapping
    public ResponseEntity<Customer> create(@Valid @RequestBody @NonNull Customer customer) { return ResponseEntity.status(201).body(customerService.create(customer)); }

    @PutMapping("/{id}")
    public Customer update(@PathVariable @NonNull Long id, @Valid @RequestBody @NonNull Customer customer) { return customerService.update(id, customer); }

    @DeleteMapping("/{id}")
    public ResponseEntity<java.util.Map<String, String>> delete(@PathVariable @NonNull Long id) {
        customerService.delete(id);
        return ResponseEntity.ok(java.util.Map.of("message", "Customer deleted successfully"));
    }
}
