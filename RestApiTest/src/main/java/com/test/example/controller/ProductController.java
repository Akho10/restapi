package com.test.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.test.example.entity.ProductEntity;
import com.test.example.service.ProductService;

@RestController
@RequestMapping(path = "/webapi") 
public class ProductController {

	@Autowired
	private ProductService productService;
//	public ProductController(ProductService productService) {
//		this.productService= productService;
//	}
	
	@GetMapping("/allProduct")
	public List<ProductEntity> productList(){
		return productService.productList();
	}
	
	@GetMapping("product/{id}")
	public ProductEntity getProductById(@PathVariable int id) {
		return productService.getProductById(id);
	}
	
	@PostMapping("/product")
	public String saveProduct(@RequestBody ProductEntity product) {
		productService.saveProduct(product);
		return "Product saved successfully";
	}
	
	@PutMapping("/product/{id}")
	public String updateProduct(@PathVariable int id, @RequestBody ProductEntity product) {
		productService.updateProduct(id, product);
		return "Product updated successfully";
	}
	
	@DeleteMapping("/product/{id}")
	public String deleteById(@PathVariable int id) {
		productService.deleteById(id);
		return "Product deleted successfully";
	}
}
