package com.example.springdatajpaimple.service;

import com.example.springdatajpaimple.entity.Product;
import com.example.springdatajpaimple.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService
{
    private final ProductRepository repository;

    public ProductService(ProductRepository repository)
    {
        this.repository = repository;
    }
    public Product save(Product product)
    {
        return repository.save(product);
    }
    public List<Product> getAll()
    {
        return repository.findAll();
    }
    //use Pagination to get all products
    /*public Page<Product> getProductsByPageNo(int page, int size)
    {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable);
    }*/

    //use sort method for multiple fields
    public List<Product> getProductUsingSorting()
    {
        Sort sort = Sort.by
                (Sort.Order.asc("name"),
                Sort.Order.desc("price"));

        return repository.findAll(sort);
    }

    public List<Product> findByName(String name)
    {
        return repository.findByName(name);
    }

    public List<Product> findByPriceGreaterThan(double price)
    {
        return repository.findByPriceGreaterThan(price);
    }
        //Use JPQL Query
    public List<Product> findByNameJPQL(String name)
    {
        return repository.findProductByNameJPQL(name);
    }
        //USE NATIVE Query
    public List<Product> findAllByPriceDescNative()
    {
        return repository.findAllOrderByPriceDescNative();
    }

    //Pagination and Sorting Combination
    public Page<Product> GetProductWithPaginationAndSorting(int page, int size, String sortBy, String direction)
    {
        Sort sort = direction.equalsIgnoreCase("asc")?
                Sort.by(sortBy).ascending():
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return repository.findAll(pageable);
    }

    public void delete(Long id)
    {
        repository.deleteById(id);
    }

}
