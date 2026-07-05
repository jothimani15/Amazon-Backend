package com.example.amazon.Service;

import com.example.amazon.Entity.Product;
import com.example.amazon.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productrepository;

    public Product saveProduct(Product product) {
        return productrepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productrepository.findAll();
    }

    public Product getProductById(Long id) {
        return productrepository.findById(id).orElse(null);
    }

    public Product updateProduct(Long id, Product product) {
        Product existing = productrepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(product.getName());
            existing.setDescription(product.getDescription());
            existing.setPrice(product.getPrice());
            existing.setStock(product.getStock());
            return productrepository.save(existing);
        }
        return null;
    }

    public void deleteProduct(Long id) {
        productrepository.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return productrepository.findByNameContainingIgnoreCase(keyword);
    }

    public List<Product> getProductsByCategory(String category) {
        return productrepository.findByCategoryIgnoreCase(category);
    }

    public List<Product> getProductsByPrice(double minPrice, double maxPrice) {
        return productrepository.findByPriceBetween(minPrice, maxPrice);
    }

    public List<Product> sortByPriceAsc() {
        return productrepository.findAll(Sort.by(Sort.Direction.ASC, "price"));
    }

    public List<Product> sortByPriceDesc() {
        return productrepository.findAll(Sort.by(Sort.Direction.DESC, "price"));
    }

    public List<Product> sortByNameAsc() {
        return productrepository.findAll(Sort.by(Sort.Direction.ASC, "name"));
    }

    public List<Product> sortByNameDesc() {
        return productrepository.findAll(Sort.by(Sort.Direction.DESC, "name"));
    }
}
