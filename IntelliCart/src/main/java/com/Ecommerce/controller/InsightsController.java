package com.Ecommerce.controller;

import com.Ecommerce.model.OrderStatus;
import com.Ecommerce.repository.CustomerOrderRepository;
import com.Ecommerce.repository.OrderItemRepository;
import com.Ecommerce.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;
import java.time.*;

@RestController
@RequestMapping("/api/insights")
public class InsightsController {
    private final ProductRepository products;
    private final CustomerOrderRepository orders;
    private final OrderItemRepository items;
    public InsightsController(ProductRepository products, CustomerOrderRepository orders, OrderItemRepository items) {
        this.products=products; this.orders=orders; this.items=items;
    }
    @GetMapping("/products/category/{name}") public Object productsByCategory(@PathVariable String name) { return products.findProductsByCategoryName(name); }
    @GetMapping("/orders/customer/{id}") public Object ordersByCustomer(@PathVariable Long id) { return orders.findByCustomerId(id); }
    @GetMapping("/cart-items/customer/{id}") public Object cartItems(@PathVariable Long id) { return items.findItemsByCustomerId(id); }
    @GetMapping("/products/top-selling") public Object topSelling() { return products.findTopSellingProducts(); }
    @GetMapping("/products/low-stock") public Object lowStock(@RequestParam(defaultValue="5") int threshold) { return products.findByStockLessThan(threshold); }
    @GetMapping("/orders/pending") public Object pendingOrders() { return orders.findByStatus(OrderStatus.PENDING); }
    @GetMapping("/revenue/category") public Object revenueByCategory() { return products.revenueByCategory(); }
    @GetMapping("/customers/most-orders") public Object customersWithMostOrders() { return orders.customersWithMostOrders(); }
    @GetMapping("/products/never-ordered") public Object neverOrdered() { return products.findProductsNeverOrdered(); }
    @GetMapping("/orders/monthly-count") public Object monthlyCount() { return orders.monthlyOrderCounts(); }
    @GetMapping("/orders/date-range") public Object dateRange(@RequestParam LocalDate start, @RequestParam LocalDate end) {
        return orders.findOrdersBetween(start.atStartOfDay(), end.plusDays(1).atStartOfDay());
    }
}
