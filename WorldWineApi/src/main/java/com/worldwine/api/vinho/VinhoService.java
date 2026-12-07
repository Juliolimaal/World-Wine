package com.worldwine.api.vinho;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class VinhoService {

    private final VinhoRepository vinhoRepository;

    public VinhoService(VinhoRepository vinhoRepository) {
        this.vinhoRepository = vinhoRepository;
    }

    public List<Vinho> list(String category, Integer limit) {
        var stream = this.vinhoRepository.findAll().stream()
                .filter(v -> category == null || category.isBlank()
                        || v.getCategory().equalsIgnoreCase(category));

        if (limit != null && limit > 0) {
            stream = stream.limit(limit);
        }
        return stream.toList();
    }

    public Optional<Vinho> findById(Long id) {
        return this.vinhoRepository.findById(id);
    }

    public Vinho save(Vinho novoVinho) {
        // Garante que será um INSERT e não UPDATE caso venha um id
        novoVinho.setId(null);
        return this.vinhoRepository.save(novoVinho);
    }

    public Vinho remove(Long id) {
        Vinho paraRemover = this.vinhoRepository.findById(id).orElse(null);
        if (paraRemover != null) {
            this.vinhoRepository.deleteById(id);
        }
        return paraRemover;
    }
}
