package org.example.projetsupplyflow.controller;

import org.example.projetsupplyflow.model.MouvementStock;
import org.example.projetsupplyflow.service.StockService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/mouvements")
public class MouvementStockController {

    private final StockService service;

    public MouvementStockController(StockService service) {
        this.service = service;
    }

    // afficher tous les mouvements
    @GetMapping
    public String listMouvements(Model model){
        model.addAttribute("mouvements", service.getAll());
        return "mouvement";
    }

    // formulaire ajout mouvement
    @GetMapping("/new")
    public String showForm(Model model){
        model.addAttribute("mouvement", new MouvementStock());
        model.addAttribute("produits",service.getAllProduits());
        return "ajouter-mouvement";
    }

    // enregistrer mouvement
    @PostMapping("/save")
    public String save(@ModelAttribute MouvementStock mouvement){
        service.save(mouvement);
        return "redirect:/mouvements";
    }
}