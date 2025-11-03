package adamandcyrine.example.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import adamandcyrine.example.project.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByBakeryId(Long bakeryId);
}
