package org.example.projetsupplyflow.service;





import org.example.projetsupplyflow.model.Produit;
import org.example.projetsupplyflow.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProduitService {

    private final ProduitRepository repo;

    public ProduitService(ProduitRepository repo) {
        this.repo = repo;
    }

    public List<Produit> getAll() { return repo.findAll(); }

    public Produit save(Produit p) { return repo.save(p); }

    public void delete(Long id) { repo.deleteById(id); }

    public Produit getById(Long id) { return repo.findById(id).orElse(null); }
}
