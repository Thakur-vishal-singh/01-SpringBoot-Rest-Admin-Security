package tech.vishal.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tech.vishal.dto.ProductDto;
import tech.vishal.service.ProductService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/product/api")
public class ProductRestApi {

	@Autowired
	ProductService productService;
	
	
	@GetMapping("/{id}")
	public ResponseEntity<ProductDto> getProductById(@PathVariable Integer id){
		return ResponseEntity.ok(productService.getProduct(id));
	}
	
	
	@GetMapping("/allProduct")
	public ResponseEntity<List<ProductDto>> getAllProduct(){
		return ResponseEntity.ok(productService.Allproduct());
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Boolean> deleteProductId(@PathVariable Integer id){
		return new ResponseEntity<Boolean>(productService.deleProduct(id),HttpStatus.OK);
	}
	
	@PostMapping("/saveProduct")
	public ResponseEntity<ProductDto> saveProduct(@RequestBody ProductDto dto){
		return new ResponseEntity<ProductDto>(productService.saveProduct(dto),HttpStatus.CREATED);	
	}
	
	
	
}
