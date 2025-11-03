package adamandcyrine.example.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import adamandcyrine.example.project.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
