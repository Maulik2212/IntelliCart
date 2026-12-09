package com.Ecommerce.repository;
import com.Ecommerce.model.CustomerOrder;
import com.Ecommerce.model.OrderStatus;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.*;
import java.util.*;
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {
 List<CustomerOrder> findByCustomerId(Long customerId);
 List<CustomerOrder> findByStatus(OrderStatus status);
 @Query("select o from CustomerOrder o where o.orderDate >= :start and o.orderDate < :end")
 List<CustomerOrder> findOrdersBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
 @Query("select o.customer.id, count(o) from CustomerOrder o group by o.customer.id order by count(o) desc")
 List<Object[]> customersWithMostOrders();
 @Query("select year(o.orderDate), month(o.orderDate), count(o) from CustomerOrder o group by year(o.orderDate), month(o.orderDate) order by year(o.orderDate), month(o.orderDate)")
 List<Object[]> monthlyOrderCounts();
}
