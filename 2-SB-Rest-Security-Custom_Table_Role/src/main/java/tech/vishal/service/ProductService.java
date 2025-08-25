package tech.vishal.service;

import java.util.List;

import tech.vishal.dto.ProductDto;

public interface ProductService {

	public ProductDto getProduct(Integer id);
	
	public List<ProductDto> Allproduct();
	
	public ProductDto saveProduct(ProductDto dto);
	
	public Boolean deleProduct(Integer id);
	
}
