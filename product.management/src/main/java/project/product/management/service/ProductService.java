package project.product.management.service;

import java.util.List;

import project.product.management.entity.Product;

public interface ProductService {
	String addProduct(Product prod);
	String updateProduct(Product prod);
	String deleteProduct(Long prod);
	Product ViewProduct(Long prod);
	
	List<Product> viewAllProducts();
}
