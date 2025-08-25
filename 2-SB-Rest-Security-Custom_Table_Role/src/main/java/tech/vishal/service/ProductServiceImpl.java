package tech.vishal.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.vishal.dto.ProductDto;
import tech.vishal.entity.Product;
import tech.vishal.exception.ProductNotFoundException;
import tech.vishal.mapper.ProductMapper;
import tech.vishal.repository.ProductRepository;

@Service
public class ProductServiceImpl {

	
	
	@Autowired
	ProductRepository productRepository; 
	
	public ProductDto getProduct(Integer id) {
		return productRepository.findById(id)
												.map(ProductMapper::convertToDto)
												.orElseThrow(
														()-> new ProductNotFoundException("product not found id :"+id+"Exception "));	
	}
	
	public List<ProductDto> Allproduct() {
		 List<ProductDto> collect = productRepository.findAll().stream().map(ProductMapper::convertToDto).collect(Collectors.toList());
		 if(!collect.isEmpty())
			 return collect;
		 else
			 throw new ProductNotFoundException("no Product Found");
	}
	

	public ProductDto saveProduct(ProductDto dto) {
		Product save = productRepository.save(ProductMapper.convertToEntity(dto));
		return ProductMapper.convertToDto(save);
	}
	
	public Boolean deleProduct(Integer id) {
	if(!productRepository.existsById(id)) 
		throw new ProductNotFoundException("No product found with this id:"+id+"to delete exception");
	else
		productRepository.deleteById(id);
		return true;
	}
	
	
}
