package com.project.productManagement.service;

import java.util.List;


import com.project.productManagement.entity.Product;


public interface ProductService {
	String addProduct(Product prod);
	String updateProduct(Product prod);
	String deleteProduct(Long prodId);
	Product viewProduct(Long prodId);
	List<Product> viewAllProducts();
}
