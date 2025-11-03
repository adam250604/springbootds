package adamandcyrine.example.project.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;

import adamandcyrine.example.project.model.Product;
import adamandcyrine.example.project.model.Bakery;
import adamandcyrine.example.project.repository.ProductRepository;
import adamandcyrine.example.project.repository.BakeryRepository;
import adamandcyrine.example.project.exception.ResourceNotFoundException;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final BakeryRepository bakeryRepository;

    public ProductService(ProductRepository productRepository, BakeryRepository bakeryRepository) {
        this.productRepository = productRepository;
        this.bakeryRepository = bakeryRepository;
    }

    public Page<Product> findAll(@NonNull Pageable pageable) { return productRepository.findAll(pageable); }

    public List<Product> findAllList() { return productRepository.findAll(); }

    public Product findById(@NonNull Long id) { return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id)); }

    public Product create(@NonNull Product p) {
        if (p.getBakery() != null && p.getBakery().getId() != null) {
            Bakery b = bakeryRepository.findById(p.getBakery().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Bakery not found: " + p.getBakery().getId()));
            p.setBakery(b);
        }
        return productRepository.save(p);
    }

    public Product update(@NonNull Long id, @NonNull Product in) {
        Product p = findById(id);
        p.setName(in.getName()); p.setPrice(in.getPrice()); p.setStock(in.getStock());
        if (in.getBakery() != null && in.getBakery().getId() != null) {
            Bakery b = bakeryRepository.findById(in.getBakery().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Bakery not found: " + in.getBakery().getId()));
            p.setBakery(b);
        }
        return productRepository.save(p);
    }

    public void delete(@NonNull Long id) { productRepository.deleteById(id); }

    public List<Product> findByBakery(@NonNull Long bakeryId) { return productRepository.findByBakeryId(bakeryId); }
}
