package com.Ecommerce.controller;
import com.Ecommerce.model.Customer;
import com.Ecommerce.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService service;
    public CustomerController(CustomerService service) { this.service = service; }
    @GetMapping public List<Customer> all() { return service.findAll(); }
    @GetMapping("/{id}") public Customer one(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public Customer create(@Valid @RequestBody Customer body) { return service.save(body); }
    @PutMapping("/{id}") public Customer update(@PathVariable Long id, @Valid @RequestBody Customer body) {
        service.findById(id);
        body.setId(id);
        return service.save(body);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { service.delete(id); }
}
