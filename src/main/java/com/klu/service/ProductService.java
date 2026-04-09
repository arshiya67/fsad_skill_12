package com.klu.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.klu.repository.ProductRepository;
import com.klu.model.Product;

@Service
public class ProductService {

    private final ProductRepository prodrepo;

    // Constructor
    public ProductService(ProductRepository prodrepo) {
        this.prodrepo = prodrepo;
    }

    // Add Product
    public String addProduct(Product prod) {
        prodrepo.save(prod);
        return "Successfully inserted";
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return prodrepo.findAll();
    }

    // Get Product By ID
    public Product getById(int id) {
        return prodrepo.findById(id).orElse(null);
    }

    // Update Product
    public Product updateProduct(int id, Product nameprod) {
        Product existing = prodrepo.findById(id).orElse(null);

        if (existing != null) {
            existing.setProdName(nameprod.getProdName());
            existing.setProdPrice(nameprod.getProdPrice());
            return prodrepo.save(existing);
        }

        return null;
    }
}
