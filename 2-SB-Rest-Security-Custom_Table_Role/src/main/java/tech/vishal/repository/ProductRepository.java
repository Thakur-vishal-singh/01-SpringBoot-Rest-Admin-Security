package tech.vishal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.vishal.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{

}
