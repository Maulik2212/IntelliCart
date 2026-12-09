package com.Ecommerce.repository;
import com.Ecommerce.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
 List<CartItem> findByCartCustomerId(Long customerId);
}
