package org.example.projetsupplyflow.controller;

import org.example.projetsupplyflow.model.Fournisseur;
import org.example.projetsupplyflow.service.FournisseurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/fournisseurs")
public class FournisseurController {

    private final FournisseurService service;

    public FournisseurController(FournisseurService service) {
        this.service = service;
    }

    // Afficher la liste des fournisseurs
    @GetMapping
    public String listFournisseurs(Model model) {
        model.addAttribute("fournisseurs", service.getAll());
        return "fournisseurs";
    }

    // Formulaire ajout
    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("fournisseur", new Fournisseur());
        return "ajouter-fournisseur";
    }

    // Sauvegarder fournisseur
    @PostMapping("/save")
    public String saveFournisseur(@ModelAttribute Fournisseur fournisseur) {
        service.save(fournisseur);
        return "redirect:/fournisseurs";
    }

    // Supprimer fournisseur
    @GetMapping("/delete/{id}")
    public String deleteFournisseur(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/fournisseurs";
    }

    // Modifier fournisseur
    @GetMapping("/edit/{id}")
    public String editFournisseur(@PathVariable Long id, Model model) {
        Fournisseur fournisseur = service.getById(id);
        model.addAttribute("fournisseur", fournisseur);
        return "ajouter-fournisseur";
    }
}