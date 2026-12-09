package com.Ecommerce.service;
import com.Ecommerce.model.Category;
import com.Ecommerce.repository.CategoryRepository;
import org.springframework.stereotype.Service;
@Service
public class CategoryService extends AbstractCrudService<Category> {
    public CategoryService(CategoryRepository repository) { super(repository); }
}
