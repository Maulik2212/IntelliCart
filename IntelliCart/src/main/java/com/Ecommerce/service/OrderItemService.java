package com.Ecommerce.service;
import com.Ecommerce.model.OrderItem;
import com.Ecommerce.repository.OrderItemRepository;
import org.springframework.stereotype.Service;
@Service
public class OrderItemService extends AbstractCrudService<OrderItem> {
    public OrderItemService(OrderItemRepository repository) { super(repository); }
}
