package adamandcyrine.example.project.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import java.util.List;
import jakarta.validation.Valid;

import adamandcyrine.example.project.model.Product;
import adamandcyrine.example.project.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) { this.productService = productService; }

    @GetMapping
    public Page<Product> all(@NonNull Pageable pageable) { return productService.findAll(pageable); }

    @GetMapping("/list")
    public List<Product> allList() { return productService.findAllList(); }

    @GetMapping("/bakery/{bakeryId}")
    public List<Product> byBakery(@PathVariable @NonNull Long bakeryId) { return productService.findByBakery(bakeryId); }

    @GetMapping("/{id}")
    public Product get(@PathVariable @NonNull Long id) { return productService.findById(id); }

    @PostMapping
    public ResponseEntity<Product> create(@Valid @RequestBody @NonNull Product product) { return ResponseEntity.status(201).body(productService.create(product)); }

    @PutMapping("/{id}")
    public Product update(@PathVariable @NonNull Long id, @Valid @RequestBody @NonNull Product product) { return productService.update(id, product); }

    @DeleteMapping("/{id}")
    public ResponseEntity<java.util.Map<String, String>> delete(@PathVariable @NonNull Long id) {
        productService.delete(id);
        return ResponseEntity.ok(java.util.Map.of("message", "Product deleted successfully"));
    }
}
