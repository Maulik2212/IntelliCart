package com.Ecommerce.controller;
import com.Ecommerce.model.OrderItem;
import com.Ecommerce.service.OrderItemService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {
    private final OrderItemService service;
    public OrderItemController(OrderItemService service) { this.service = service; }
    @GetMapping public List<OrderItem> all() { return service.findAll(); }
    @GetMapping("/{id}") public OrderItem one(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public OrderItem create(@Valid @RequestBody OrderItem body) { return service.save(body); }
    @PutMapping("/{id}") public OrderItem update(@PathVariable Long id, @Valid @RequestBody OrderItem body) {
        service.findById(id);
        body.setId(id);
        return service.save(body);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
