package com.example.springdatajpaimple.service;

import com.example.springdatajpaimple.entity.Customer;
import com.example.springdatajpaimple.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CustomerService
{
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository)
    {
        this.repository = repository;
    }

    public Customer save(Customer customer)
    {
        return repository.save(customer);
    }
    public Iterable<Customer> getAll()
    {
        return repository.findAll();
    }
    public Customer getById(Long id)
    {
        return repository.findById(id).orElse(null);
    }
    public void delete(Long id)
    {
        repository.deleteById(id);
    }


}
