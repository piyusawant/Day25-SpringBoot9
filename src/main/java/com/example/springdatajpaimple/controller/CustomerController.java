package com.example.springdatajpaimple.controller;

import com.example.springdatajpaimple.entity.Customer;
import com.example.springdatajpaimple.service.CustomerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController
{
    private final CustomerService service;

    public CustomerController(CustomerService service)
    {
        this.service = service;
    }
    @PostMapping
    public Customer add(@RequestBody Customer customer)
    {
        return service.save(customer);
    }
    @GetMapping
    public Iterable<Customer> getAll()
    {
        return service.getAll();
    }
    @GetMapping("/{id}")
    public Customer getById(Long id)
    {
        return service.getById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id)
    {
        service.delete(id);
    }
}
