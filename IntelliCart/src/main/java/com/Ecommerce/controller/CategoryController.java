package com.Ecommerce.controller;
import com.Ecommerce.model.Category;
import com.Ecommerce.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryService service;
    public CategoryController(CategoryService service) { this.service = service; }
    @GetMapping public List<Category> all() { return service.findAll(); }
    @GetMapping("/{id}") public Category one(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public Category create(@Valid @RequestBody Category body) { return service.save(body); }
    @PutMapping("/{id}") public Category update(@PathVariable Long id, @Valid @RequestBody Category body) {
        service.findById(id);
        body.setId(id);
        return service.save(body);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
