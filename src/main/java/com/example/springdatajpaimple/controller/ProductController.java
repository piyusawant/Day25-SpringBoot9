package com.example.springdatajpaimple.controller;

import com.example.springdatajpaimple.entity.Product;
import com.example.springdatajpaimple.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController
{
    private final ProductService service;

    public ProductController(ProductService service)
    {
        this.service = service;
    }

    @PostMapping
    public Product add(@RequestBody Product product)
    {
        return service.save(product);
    }

    @GetMapping
    public List<Product> getAll()
    {
        return service.getAll();
    }

  /*  @GetMapping("/page")
    public Page<Product> getProductByPageNo(@RequestParam int page, @RequestParam int size)
    {
        return service.getProductsByPageNo(page, size);
    }*/

    @GetMapping("/sort")
    public List<Product> getProductsUsingSorting()
    {
        return service.getProductUsingSorting();
    }

    @GetMapping("/by-name")
    public List<Product> getByName(@RequestParam String name)
    {
        return service.findByName(name);
    }

    @GetMapping("/by-greater-price")
    public List<Product> getByPriceGreater(@RequestParam double price)
    {
        return service.findByPriceGreaterThan(price);
    }

    @GetMapping("/jpql/by-name")
    public List<Product> getProductByNameJPQL(@RequestParam String name)
    {
        return service.findByNameJPQL(name);
    }

    @GetMapping("/native/order-by-price")
    public List<Product> getAllOrderByPriceDescNative()
    {
        return service.findAllByPriceDescNative();
    }
    //paging and sorting Combination
    @GetMapping("/page-sort")
    public Page<Product> getProductWithPaginationAndSorting(@RequestParam int page, @RequestParam int size,
    @RequestParam String sortBy, @RequestParam String direction)
    {
        return service.GetProductWithPaginationAndSorting(page,size,sortBy, direction);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id)
    {
        service.delete(id);
    }
}
