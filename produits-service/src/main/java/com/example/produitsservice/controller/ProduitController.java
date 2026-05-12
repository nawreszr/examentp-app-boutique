package com.example.produitsservice.controller;

import com.example.produitsservice.entity.Produit;
import com.example.produitsservice.service.ProduitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping
    public List<Produit> listProduits(@RequestParam(name = "categorieId", required = false) Long categorieId) {
        if (categorieId != null) {
            return produitService.findByCategorieId(categorieId);
        }
        return produitService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produit> getProduit(@PathVariable Long id) {
        return produitService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Produit> createProduit(@RequestBody Produit produit) {
        Produit saved = produitService.save(produit);
        return ResponseEntity.ok(saved);
    }
}
