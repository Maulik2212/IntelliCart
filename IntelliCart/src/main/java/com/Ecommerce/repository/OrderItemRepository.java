package com.Ecommerce.repository;
import com.Ecommerce.model.OrderItem;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
 @Query("select oi from OrderItem oi where oi.order.customer.id=:customerId")
 List<OrderItem> findItemsByCustomerId(@Param("customerId") Long customerId);
}
