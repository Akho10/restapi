package com.test.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.test.example.entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity,Integer>{

}
