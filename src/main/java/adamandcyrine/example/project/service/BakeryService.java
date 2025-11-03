package adamandcyrine.example.project.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;

import adamandcyrine.example.project.model.Bakery;
import adamandcyrine.example.project.repository.BakeryRepository;
import adamandcyrine.example.project.exception.ResourceNotFoundException;

@Service
@Transactional
public class BakeryService {

    private final BakeryRepository bakeryRepository;

    public BakeryService(BakeryRepository bakeryRepository) { this.bakeryRepository = bakeryRepository; }

    public Page<Bakery> findAll(@NonNull Pageable pageable) { return bakeryRepository.findAll(pageable); }

    public List<Bakery> findAllList() { return bakeryRepository.findAll(); }

    public Bakery findById(@NonNull Long id) { return bakeryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Bakery not found: " + id)); }

    public Bakery create(@NonNull Bakery bakery) { return bakeryRepository.save(bakery); }

    public Bakery update(@NonNull Long id, @NonNull Bakery in) {
        Bakery b = findById(id);
        b.setName(in.getName()); b.setAddress(in.getAddress());
        return bakeryRepository.save(b);
    }

    public void delete(@NonNull Long id) { bakeryRepository.deleteById(id); }
}
