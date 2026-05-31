package com.codigo.Service.Impl;

import com.codigo.Entity.Customer;
import com.codigo.Repository.CustomerRepository;
import com.codigo.Service.CustomerService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CustomServiceImpl implements CustomerService {

    @Autowired
    private final CustomerRepository customerRepository;

    public CustomServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    @Override
    public Customer create(Customer customer) {
        log.info("Creando el cliente: {}", customer.getName());
        return customerRepository.save(customer);
    }
}
