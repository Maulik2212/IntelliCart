package com.Ecommerce.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public abstract class AbstractCrudService<T> {
    protected final JpaRepository<T, Long> repository;
    protected AbstractCrudService(JpaRepository<T, Long> repository) { this.repository = repository; }
    @Transactional(readOnly=true) public List<T> findAll() { return repository.findAll(); }
    @Transactional(readOnly=true) public T findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Record not found: " + id));
    }
    public T save(T entity) { return repository.save(entity); }
    public void delete(Long id) { repository.deleteById(id); }
}
