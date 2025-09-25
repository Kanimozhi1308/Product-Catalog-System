package com.product.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product.catalog.entity.Products;

@Repository
public interface ProductRepository extends JpaRepository<Products, Long> {

}
