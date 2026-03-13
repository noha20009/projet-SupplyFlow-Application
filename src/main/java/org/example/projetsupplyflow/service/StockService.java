package org.example.projetsupplyflow.service;





import org.example.projetsupplyflow.model.MouvementStock;
import org.example.projetsupplyflow.model.Produit;
import org.example.projetsupplyflow.repository.MouvementStockRepository;
import org.example.projetsupplyflow.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StockService {

    private final MouvementStockRepository repo;
    private final ProduitRepository produitRepository;

    public StockService(MouvementStockRepository repo, ProduitRepository produitRepository) {
        this.repo = repo;
        this.produitRepository = produitRepository;
    }

    public List<MouvementStock> getAll() { return repo.findAll(); }
     public List<Produit> getAllProduits(){ return produitRepository.findAll();}

    public MouvementStock save(MouvementStock m) {

        Produit p = produitRepository.findById(m.getProduit().getId()).orElseThrow();
        if (p.getQuantite()==null){
            p.setQuantite(0);
        }

        if(m.getType().equals("ENTREE")){
            p.setQuantite(p.getQuantite() + m.getQuantite());
        }
        else if(m.getType().equals("SORTIE")){
            p.setQuantite(p.getQuantite() - m.getQuantite());
        }
        produitRepository.save(p);
        return repo.save(m);

    }
}
