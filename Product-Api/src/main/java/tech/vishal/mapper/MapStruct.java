package tech.vishal.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import tech.vishal.dto.ProductDTO;
import tech.vishal.entity.Product;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MapStruct {

	MapStruct instance = Mappers.getMapper(MapStruct.class);
	
	ProductDTO toDto(Product product);
	
	Product toEntity(ProductDTO productDTO);
	
	List<ProductDTO> toDtoList(List<Product> products);
	
	List<Product> toEntityList(List<ProductDTO> dtos);
	
    void updateEntityFromDto(ProductDTO dto, @MappingTarget Product product);
	
}
