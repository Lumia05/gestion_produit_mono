package com.example.monolithic.monolithic_app.controller;

import com.example.monolithic.monolithic_app.model.Product;
import com.example.monolithic.monolithic_app.exception.ResourceNotFoundException;
import com.example.monolithic.monolithic_app.service.ProductService;  // ✅ CORRECTION ICI
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des Products
 * Endpoints : /api/products
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    /**
     * GET /api/products
     * Récupère tous les produits
     * @return Liste de tous les produits
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }
    
    /**
     * GET /api/products/{id}
     * Récupère un produit par ID
     * @param id Identifiant du produit
     * @return Produit trouvé ou 404
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        try {
            Product product = productService.getProductById(id);
            return ResponseEntity.ok(product);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * POST /api/products
     * Crée un nouveau produit
     * @param product Données du produit
     * @return Produit créé avec statut 201
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product createdProduct = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }
    
    /**
     * PUT /api/products/{id}
     * Met à jour un produit existant
     * @param id Identifiant du produit
     * @param productDetails Nouvelles données
     * @return Produit mis à jour ou 404
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        try {
            Product updatedProduct = productService.updateProduct(id, productDetails);
            return ResponseEntity.ok(updatedProduct);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * DELETE /api/products/{id}
     * Supprime un produit
     * @param id Identifiant du produit
     * @return 204 si supprimé, 404 sinon
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.noContent().build();
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * GET /api/products/category/{category}
     * Filtre les produits par catégorie
     * @param category Catégorie recherchée
     * @return Liste des produits de cette catégorie
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        List<Product> products = productService.getProductsByCategory(category);
        return ResponseEntity.ok(products);
    }
    
    /**
     * GET /api/products/in-stock
     * Récupère les produits en stock
     * @return Liste des produits disponibles
     */
    @GetMapping("/in-stock")
    public ResponseEntity<List<Product>> getProductsInStock() {
        List<Product> products = productService.getProductsInStock();
        return ResponseEntity.ok(products);
    }
    
    /**
     * GET /api/products/search?keyword={keyword}
     * Recherche des produits par nom
     * @param keyword Mot-clé à rechercher
     * @return Liste des produits correspondants
     */
    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword) {
        List<Product> products = productService.searchProductsByName(keyword);
        return ResponseEntity.ok(products);
    }
}