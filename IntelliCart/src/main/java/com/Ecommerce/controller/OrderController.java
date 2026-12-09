package com.Ecommerce.controller;
import com.Ecommerce.model.CustomerOrder;
import com.Ecommerce.service.CustomerOrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final CustomerOrderService service;
    public OrderController(CustomerOrderService service) { this.service = service; }
    @GetMapping public List<CustomerOrder> all() { return service.findAll(); }
    @GetMapping("/{id}") public CustomerOrder one(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public CustomerOrder create(@Valid @RequestBody CustomerOrder body) { return service.save(body); }
    @PutMapping("/{id}") public CustomerOrder update(@PathVariable Long id, @Valid @RequestBody CustomerOrder body) {
        service.findById(id);
        body.setId(id);
        return service.save(body);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
