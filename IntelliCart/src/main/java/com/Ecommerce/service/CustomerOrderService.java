package com.Ecommerce.service;
import com.Ecommerce.model.CustomerOrder;
import com.Ecommerce.repository.CustomerOrderRepository;
import org.springframework.stereotype.Service;
@Service
public class CustomerOrderService extends AbstractCrudService<CustomerOrder> {
    public CustomerOrderService(CustomerOrderRepository repository) { super(repository); }
}
