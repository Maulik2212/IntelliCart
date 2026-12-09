package com.Ecommerce.repository;
import com.Ecommerce.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface CartRepository extends JpaRepository<Cart, Long> {
 Optional<Cart> findByCustomerId(Long customerId);
}
