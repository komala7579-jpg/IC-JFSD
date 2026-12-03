package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.example.demo.Model.ProductEntity;
import com.example.demo.Repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductController {

   
    ProductRepository repo;

    // 1. Add Product
    @PostMapping
    public ProductEntity addProduct(@Valid @RequestBody ProductEntity product) {

        product.setAvailability(product.getQuantity() > 0);

        return repo.save(product);
    }

    // 2. Get All Products
    @GetMapping
    public List<ProductEntity> getAllProducts() {
        return repo.findAll();
    }

    // 3. Get Product By ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable int id) {

        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. Update Product
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable int id,
            @Valid @RequestBody ProductEntity product) {

        ProductEntity old = repo.findById(id).orElse(null);

        if (old == null) {
            return ResponseEntity.notFound().build();
        }

        old.setProductName(product.getProductName());
        old.setCategory(product.getCategory());
        old.setBrand(product.getBrand());
        old.setPrice(product.getPrice());
        old.setQuantity(product.getQuantity());
        old.setSupplierName(product.getSupplierName());

        old.setAvailability(product.getQuantity() > 0);

        return ResponseEntity.ok(repo.save(old));
    }

    // 5. Delete Product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {

        if (repo.existsById(id)) {
            repo.deleteById(id);
            return ResponseEntity.ok("Product Deleted Successfully");
        }

        return ResponseEntity.status(404).body("Product ID Not Found");
    }

    // 6. Search By Category
    @GetMapping("/category/{category}")
    public List<ProductEntity> getByCategory(
            @PathVariable String category) {

        return repo.findByCategoryIgnoreCase(category);
    }

    // 7. Search By Brand
    @GetMapping("/brand/{brand}")
    public List<ProductEntity> getByBrand(
            @PathVariable String brand) {

        return repo.findByBrandIgnoreCase(brand);
    }

    // 8. Low Stock Products
    @GetMapping("/low-stock/{quantity}")
    public List<ProductEntity> getLowStock(
            @PathVariable int quantity) {

        return repo.findByQuantityLessThan(quantity);
    }

    // 9. Available Products
    @GetMapping("/available")
    public List<ProductEntity> getAvailableProducts() {

        return repo.findByAvailabilityTrue();
    }
}