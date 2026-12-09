package com.Ecommerce.controller;
import com.Ecommerce.model.CartItem;
import com.Ecommerce.service.CartItemService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/cart-items")
public class CartItemController {
    private final CartItemService service;
    public CartItemController(CartItemService service) { this.service = service; }
    @GetMapping public List<CartItem> all() { return service.findAll(); }
    @GetMapping("/{id}") public CartItem one(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public CartItem create(@Valid @RequestBody CartItem body) { return service.save(body); }
    @PutMapping("/{id}") public CartItem update(@PathVariable Long id, @Valid @RequestBody CartItem body) {
        service.findById(id);
        body.setId(id);
        return service.save(body);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
