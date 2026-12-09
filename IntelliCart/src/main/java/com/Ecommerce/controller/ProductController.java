package com.Ecommerce.controller;
import com.Ecommerce.model.Product;
import com.Ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) { this.service = service; }
    @GetMapping public List<Product> all() { return service.findAll(); }
    @GetMapping("/{id}") public Product one(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public Product create(@Valid @RequestBody Product body) { return service.save(body); }
    @PutMapping("/{id}") public Product update(@PathVariable Long id, @Valid @RequestBody Product body) {
        service.findById(id);
        body.setId(id);
        return service.save(body);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
