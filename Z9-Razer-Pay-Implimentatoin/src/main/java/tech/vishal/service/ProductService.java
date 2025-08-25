package tech.vishal.service;

import java.util.List;

import tech.vishal.entity.Product;

public interface ProductService {

	
    public List<Product> getAllProducts();
	
    public Product getProductById(Long id);
	
}
