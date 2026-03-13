package org.example.projetsupplyflow.repository;

import org.example.projetsupplyflow.model.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {
}