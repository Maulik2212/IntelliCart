package com.Ecommerce.controller;
import com.Ecommerce.model.Cart;
import com.Ecommerce.service.CartService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/carts")
public class CartController {
    private final CartService service;
    public CartController(CartService service) { this.service = service; }
    @GetMapping public List<Cart> all() { return service.findAll(); }
    @GetMapping("/{id}") public Cart one(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public Cart create(@Valid @RequestBody Cart body) { return service.save(body); }
    @PutMapping("/{id}") public Cart update(@PathVariable Long id, @Valid @RequestBody Cart body) {
        service.findById(id);
        body.setId(id);
        return service.save(body);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
