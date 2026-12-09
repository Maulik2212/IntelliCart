package com.Ecommerce.repository;
import com.Ecommerce.model.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface ProductRepository extends JpaRepository<Product, Long> {
 @Query("select distinct p from Product p join p.categories c where lower(c.name)=lower(:name)")
 List<Product> findProductsByCategoryName(@Param("name") String name);
 List<Product> findTop10ByOrderByIdDesc();
 List<Product> findByStockLessThan(int threshold);
 @Query("select p from Product p where p.id not in (select oi.product.id from OrderItem oi)")
 List<Product> findProductsNeverOrdered();
 @Query("select p from Product p join OrderItem oi on oi.product=p group by p order by sum(oi.quantity) desc")
 List<Product> findTopSellingProducts();
 @Query("select c.name, coalesce(sum(oi.quantity * oi.unitPrice),0) from Category c join c.products p join OrderItem oi on oi.product=p group by c.name")
 List<Object[]> revenueByCategory();
}
