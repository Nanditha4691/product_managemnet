package com.project.productManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.productManagement.entity.Product;


public interface ProductRepository extends JpaRepository<Product, Long>{

}
