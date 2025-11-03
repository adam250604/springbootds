package adamandcyrine.example.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import adamandcyrine.example.project.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
