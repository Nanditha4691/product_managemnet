package project.product.management.service;

import java.util.List;

import project.product.management.entity.Product;
import project.product.management.repository.ProductRepository;

public class ProductServiceImplementation implements ProductService{

	ProductRepository repo;
	
	public ProductServiceImplementation(ProductRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
	public String addProduct(Product prod) {
		repo.save(prod);
		return "Product added successfully";
	}

	@Override
	public String updateProduct(Product prod) {
		repo.save(prod);
		return "Product updated successfully";
	}

	@Override
	public String deleteProduct(Long prodId) {
		repo.deleteById(prodId);
		return "Product Deleted Successfully";
	}

	@Override
	public Product ViewProduct(Long prodId) {
		
		return repo.findById(prodId).get();
	}

	@Override
	public List<Product> viewAllProducts() {
		return repo.findAll();
	}

}
