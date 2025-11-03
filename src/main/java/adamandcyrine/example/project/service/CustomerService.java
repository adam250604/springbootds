package adamandcyrine.example.project.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;

import adamandcyrine.example.project.model.Customer;
import adamandcyrine.example.project.repository.CustomerRepository;
import adamandcyrine.example.project.exception.ResourceNotFoundException;

@Service
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) { this.customerRepository = customerRepository; }

    public Page<Customer> findAll(@NonNull Pageable pageable) { return customerRepository.findAll(pageable); }

    public List<Customer> findAllList() { return customerRepository.findAll(); }

    public Customer findById(@NonNull Long id) { return customerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id)); }

    public Customer create(@NonNull Customer c) {
        customerRepository.findByEmail(c.getEmail()).ifPresent(existing -> { throw new IllegalArgumentException("Email already used"); });
        return customerRepository.save(c);
    }

    public Customer update(@NonNull Long id, @NonNull Customer in) {
        Customer c = findById(id);
        c.setName(in.getName()); c.setEmail(in.getEmail());
        return customerRepository.save(c);
    }

    public void delete(@NonNull Long id) { customerRepository.deleteById(id); }
}
