package com.example.monolithic.monolithic_app.service;

import com.example.monolithic.monolithic_app.model.Product;
import com.example.monolithic.monolithic_app.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * Service gérant les opérations CRUD sur Product
 * Stockage en mémoire avec ArrayList
 */
@Service
public class ProductService {
    
    // Stockage en mémoire (données perdues au redémarrage)
    private final List<Product> productStorage = new ArrayList<>();
    
    // Générateur d'ID auto-incrémenté
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    /**
     * Constructeur : Initialise avec des données de test
     */
    public ProductService() {
        // Données de test préchargées
        createProduct(new Product(null, "Laptop Dell", new BigDecimal("899.99"), 15));
        createProduct(new Product(null, "iPhone 15", new BigDecimal("1299.99"), 30));
        createProduct(new Product(null, "Clavier mécanique", new BigDecimal("79.99"), 50));
        
        // Ajouter des catégories
        productStorage.get(0).setCategory("Informatique");
        productStorage.get(1).setCategory("Smartphone");
        productStorage.get(2).setCategory("Accessoires");
    }
    
    /**
     * Récupère tous les produits
     * @return Liste de tous les produits en mémoire
     */
    public List<Product> getAllProducts() {
        return new ArrayList<>(productStorage);
    }
    
    /**
     * Récupère un produit par son ID
     * @param id Identifiant du produit
     * @return Product trouvé
     * @throws ResourceNotFoundException si non trouvé
     */
    public Product getProductById(Long id) {
        return productStorage.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Product", id));
    }
    
    /**
     * Crée un nouveau produit
     * @param product Produit à créer
     * @return Produit créé avec ID généré
     */
    public Product createProduct(Product product) {
        product.setId(idGenerator.getAndIncrement());
        product.setCreatedAt(LocalDateTime.now());
        productStorage.add(product);
        return product;
    }
    
    /**
     * Met à jour un produit existant
     * @param id ID du produit à mettre à jour
     * @param productDetails Nouvelles données
     * @return Produit mis à jour
     * @throws ResourceNotFoundException si non trouvé
     */
    public Product updateProduct(Long id, Product productDetails) {
        Product existingProduct = getProductById(id);
        
        existingProduct.setName(productDetails.getName());
        existingProduct.setDescription(productDetails.getDescription());
        existingProduct.setPrice(productDetails.getPrice());
        existingProduct.setStock(productDetails.getStock());
        existingProduct.setCategory(productDetails.getCategory());
        existingProduct.setUpdatedAt(LocalDateTime.now());
        
        return existingProduct;
    }
    
    /**
     * Supprime un produit
     * @param id ID du produit à supprimer
     * @throws ResourceNotFoundException si non trouvé
     */
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productStorage.remove(product);
    }
    
    /**
     * Filtre les produits par catégorie
     * @param category Catégorie recherchée
     * @return Liste des produits de cette catégorie
     */
    public List<Product> getProductsByCategory(String category) {
        return productStorage.stream()
                .filter(product -> product.getCategory() != null && 
                        product.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
    
    /**
     * Récupère les produits en stock
     * @return Liste des produits avec stock > 0
     */
    public List<Product> getProductsInStock() {
        return productStorage.stream()
                .filter(product -> product.getStock() > 0)
                .collect(Collectors.toList());
    }
    
    /**
     * Recherche des produits par nom (contient)
     * @param keyword Mot-clé à rechercher
     * @return Liste des produits correspondants
     */
    public List<Product> searchProductsByName(String keyword) {
        return productStorage.stream()
                .filter(product -> product.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}
