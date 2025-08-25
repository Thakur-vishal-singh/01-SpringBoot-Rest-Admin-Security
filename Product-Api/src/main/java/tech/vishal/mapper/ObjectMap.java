package tech.vishal.mapper;


import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.databind.ObjectMapper;

import tech.vishal.dto.ProductDTO;
import tech.vishal.entity.Product;

public class ObjectMap {

	
	public static final ObjectMapper MAPPER = new ObjectMapper();
	
	public static ProductDTO convertToDto(Product product) {
		return MAPPER.convertValue(product, ProductDTO.class);
	}
	
	public static Product convertToEntity(ProductDTO dto) {
		return MAPPER.convertValue(dto,Product.class);
	}
	
	public static List<ProductDTO> convertToDtoList(List<Product> products) {
		return products.stream()
							  .map(product ->MAPPER.convertValue(product, ProductDTO.class))
							  .collect(Collectors.toList());
	}
	
	public static List<Product> convertToEntityList(List<ProductDTO> dtos) {
		return dtos.stream()
						.map(dto -> MAPPER.convertValue(dto, Product.class))
						.collect(Collectors.toList());
	}
	
	
	
}
