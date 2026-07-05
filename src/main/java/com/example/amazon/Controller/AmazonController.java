    package com.example.amazon.Controller;

    import com.example.amazon.Entity.Product;
    import com.example.amazon.Service.AmazonService;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    @RequestMapping("/api/products")
    public class AmazonController {
        @Autowired
        private AmazonService amazonservice;

        @GetMapping
        public List<Product> getProducts() {
            return amazonservice.getAllProducts();
        }

        @PostMapping
        public Product addProduct(@RequestBody Product product) {
            return amazonservice.saveProduct(product);
        }
    }
