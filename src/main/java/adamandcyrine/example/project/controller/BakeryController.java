package adamandcyrine.example.project.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import jakarta.validation.Valid;

import adamandcyrine.example.project.model.Bakery;
import adamandcyrine.example.project.service.BakeryService;

@RestController
@RequestMapping("/api/bakeries")
public class BakeryController {

    private final BakeryService bakeryService;

    public BakeryController(BakeryService bakeryService) { this.bakeryService = bakeryService; }

    @GetMapping
    public Page<Bakery> all(@NonNull Pageable pageable) { return bakeryService.findAll(pageable); }

    @GetMapping("/list")
    public java.util.List<Bakery> allList() { return bakeryService.findAllList(); }

    @GetMapping("/{id}")
    public Bakery get(@PathVariable @NonNull Long id) { return bakeryService.findById(id); }

    @PostMapping
    public ResponseEntity<Bakery> create(@Valid @RequestBody @NonNull Bakery bakery) { return ResponseEntity.status(201).body(bakeryService.create(bakery)); }

    @PutMapping("/{id}")
    public Bakery update(@PathVariable @NonNull Long id, @Valid @RequestBody @NonNull Bakery bakery) { return bakeryService.update(id, bakery); }

    @DeleteMapping("/{id}")
    public ResponseEntity<java.util.Map<String, String>> delete(@PathVariable @NonNull Long id) {
        bakeryService.delete(id);
        return ResponseEntity.ok(java.util.Map.of("message", "Bakery deleted successfully"));
    }
}
