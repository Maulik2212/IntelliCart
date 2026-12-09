package com.Ecommerce.service;
import com.Ecommerce.model.Product;
import com.Ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;
@Service
public class ProductService extends AbstractCrudService<Product> {
    public ProductService(ProductRepository repository) { super(repository); }
}
