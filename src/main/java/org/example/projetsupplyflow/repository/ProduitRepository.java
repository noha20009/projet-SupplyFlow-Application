package org.example.projetsupplyflow.repository;


import org.example.projetsupplyflow.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}