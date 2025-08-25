package tech.vishal.mapper;

import org.modelmapper.ModelMapper;

import tech.vishal.dto.ProductDto;
import tech.vishal.entity.Product;

public class ProductMapper {

	private static final ModelMapper 	MODELMAPPER = new ModelMapper();
	
	public static ProductDto convertToDto(Product productEntity) {
		return MODELMAPPER.map(productEntity, ProductDto.class);
	}
	
	public static Product convertToEntity(ProductDto productDto) {
		return MODELMAPPER.map(productDto, Product.class);
	}
	
	
}
