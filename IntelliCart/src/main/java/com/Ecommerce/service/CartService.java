package com.Ecommerce.service;
import com.Ecommerce.model.Cart;
import com.Ecommerce.repository.CartRepository;
import org.springframework.stereotype.Service;
@Service
public class CartService extends AbstractCrudService<Cart> {
    public CartService(CartRepository repository) { super(repository); }
}
