package com.test.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.example.entity.ProductEntity;
import com.test.example.repo.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	//list all
	public List<ProductEntity> productList(){
		return productRepository.findAll();
	}
	//getById
	public ProductEntity getProductById(int id) {
		return productRepository.findById(id).orElseThrow();
	}
	//add
	public void saveProduct(ProductEntity product) {
		 productRepository.save(product);
	}
	//update
	public void updateProduct(int id,ProductEntity product) {
		//findById
		ProductEntity existingProduct = productRepository.findById(id).orElseThrow();
		
		//set values
		existingProduct.setName(product.getName());
		existingProduct.setDescription(product.getDescription());
		//save
		productRepository.save(existingProduct);
		
	}
	//deletebyId
	public void deleteById(int id) {
		productRepository.deleteById(id);
	}
	
}
