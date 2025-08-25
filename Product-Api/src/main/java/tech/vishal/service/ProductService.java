package tech.vishal.service;


import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import tech.vishal.dto.ProductDTO;
import tech.vishal.entity.Product;
import tech.vishal.entity.ProductCategory;
import tech.vishal.mapper.MapStruct;
import tech.vishal.repository.ProductCategoryRepository;
import tech.vishal.repository.ProductRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductCategoryRepository categoryRepository;
    private final MapStruct mapper;
    
    // Convert entity to DTO  // this also we can do it but this is not good because how much we have field those many method have to convert 
    private ProductDTO toDTO(Product product) {
        Long categoryId = product.getProductCategory() != null ? product.getProductCategory().getId() : null;
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getTitle(),
                product.getDescription(),
                product.getImgUrl(),
                categoryId
        );
    }

    // Convert DTO to entity (for create or update) // this also we can do it but this is not good because how much we have field those many method have to convert 
    private Product toEntity(ProductDTO dto) {
        Product product = new Product();
        product.setId(dto.getId());
        product.setName(dto.getName());
        product.setTitle(dto.getTitle());
        product.setDescription(dto.getDescription());
        product.setImgUrl(dto.getImgUrl());
        if (dto.getProductCategoryId() != null) {
            Optional<ProductCategory> catOpt = categoryRepository.findById(dto.getProductCategoryId());
            catOpt.ifPresent(product::setProductCategory);
        }
        return product;
    }

    // List with pagination
    public Page<ProductDTO> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("created").descending());
        return productRepository.findAll(pageable).map(this::toDTO);
    }

    // Find by id
    public Optional<ProductDTO> getProduct(Long id) {
        return productRepository.findById(id).map(this::toDTO);
    }

    // Create
    public ProductDTO createProduct(ProductDTO dto) {
        Product product = toEntity(dto);
        Product saved = productRepository.save(product);
        return toDTO(saved);
    }

    // Update (PUT)
    public Optional<ProductDTO> updateProduct(Long id, ProductDTO dto) {
        return productRepository.findById(id).map(existing -> {
            existing.setName(dto.getName());
            existing.setTitle(dto.getTitle());
            existing.setDescription(dto.getDescription());
            existing.setImgUrl(dto.getImgUrl());
            if (dto.getProductCategoryId() != null) {
                categoryRepository.findById(dto.getProductCategoryId())
                        .ifPresent(existing::setProductCategory);
            } else {
                existing.setProductCategory(null);
            }
            Product updated = productRepository.save(existing);
            return toDTO(updated);
        });
    }
    
    

    // Patch (partial update)
    public Optional<ProductDTO> patchProduct(Long id, ProductDTO dto) {
        return productRepository.findById(id).map(existing -> {
            if (dto.getName() != null) existing.setName(dto.getName());
            if (dto.getTitle() != null) existing.setTitle(dto.getTitle());
            if (dto.getDescription() != null) existing.setDescription(dto.getDescription());
            if (dto.getImgUrl() != null) existing.setImgUrl(dto.getImgUrl());
            if (dto.getProductCategoryId() != null) {
                categoryRepository.findById(dto.getProductCategoryId())
                        .ifPresent(existing::setProductCategory);
            }
            Product updated = productRepository.save(existing);
            return toDTO(updated);
        });
    }

    // Delete
    public boolean deleteProduct(Long id) {
        if (!productRepository.existsById(id)) return false;
        productRepository.deleteById(id);
        return true;
    }
    
    public Iterable<ProductDTO> saveAllProduct(Iterable<ProductDTO> listProduct){
    	List<ProductDTO> dtoList = (List<ProductDTO>) listProduct; // to store the product we use this 
    	List<Product> entityList = mapper.toEntityList(dtoList);
    	List<Product> saveAll = productRepository.saveAll(entityList);
    	return mapper.toDtoList(saveAll);
    }
    
}