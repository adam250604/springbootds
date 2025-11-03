package adamandcyrine.example.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import adamandcyrine.example.project.model.Bakery;

public interface BakeryRepository extends JpaRepository<Bakery, Long> {
}
