package com.Ecommerce.service;
import com.Ecommerce.model.Customer;
import com.Ecommerce.repository.CustomerRepository;
import org.springframework.stereotype.Service;
@Service
public class CustomerService extends AbstractCrudService<Customer> {
    public CustomerService(CustomerRepository repository) { super(repository); }
}
