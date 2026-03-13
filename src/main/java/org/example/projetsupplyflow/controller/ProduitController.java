package org.example.projetsupplyflow.controller;

import org.example.projetsupplyflow.model.Produit;
import org.example.projetsupplyflow.service.ProduitService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    private final ProduitService service;

    public ProduitController(ProduitService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("produits", service.getAll());
        return "produits";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("produit", new Produit());
        return "ajouter-produits";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Produit produit) {
        service.save(produit);
        return "redirect:/produits";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("produit", service.getById(id));
        return "ajouter-produits";
    }

    @PostMapping("/edit")
    public String edit(@ModelAttribute Produit produit) {
        service.save(produit);
        return "redirect:/produits";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/produits";
    }
}