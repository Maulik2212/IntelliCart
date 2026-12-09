package com.Ecommerce.service;
import com.Ecommerce.model.CartItem;
import com.Ecommerce.repository.CartItemRepository;
import org.springframework.stereotype.Service;
@Service
public class CartItemService extends AbstractCrudService<CartItem> {
    public CartItemService(CartItemRepository repository) { super(repository); }
}
