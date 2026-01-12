package com.example.springdatajpaimple.repository;

import com.example.springdatajpaimple.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>
{

    // find product by its name
    List<Product> findByName(String name);

    //find products by price greater than
    List<Product> findByPriceGreaterThan(double price);

    //Find product by name use JPQL
    @Query("SELECT p FROM Product p WHERE p.name = :name")
    List<Product> findProductByNameJPQL(@Param("name") String name);

    //Find products ordered by price descending
    @Query(value = "SELECT * FROM product ORDER BY price DESC", nativeQuery = true)
    List<Product> findAllOrderByPriceDescNative();

}
