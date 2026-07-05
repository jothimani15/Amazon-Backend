package com.example.amazon.Controller;

import com.example.amazon.Entity.Product;
import com.example.amazon.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productservice;

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productservice.saveProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productservice.getAllProducts();
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String keyword) {
        return productservice.searchProducts(keyword);
    }

        @GetMapping("/price")
        public List<Product> getProductsByPrice(
        @RequestParam double minPrice,
        @RequestParam double maxPrice) {

            return productservice.getProductsByPrice(minPrice, maxPrice);
        }


    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productservice.getProductById(id);
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productservice.getProductsByCategory(category);
    }

    @GetMapping("/sort/priceAsc")
    public List<Product> sortPriceAsc() {
        return productservice.sortByPriceAsc();
    }

    @GetMapping("/sort/priceDesc")
    public List<Product> sortPriceDesc() {
        return productservice.sortByPriceDesc();
    }

    @GetMapping("/sort/nameAsc")
    public List<Product> sortNameAsc() {
        return productservice.sortByNameAsc();
    }

    @GetMapping("/sort/nameDesc")
    public List<Product> sortNameDesc() {
        return productservice.sortByNameDesc();
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return productservice.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productservice.deleteProduct(id);
        return "Product deleted successfully!";
    }
}
