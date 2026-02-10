package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.Product;
import com.cg.BiteBeeFoodApplication.repository.ProductRepository;

@Service
public class ProductServices {
	@Autowired
	ProductRepository repo;

	// 1.Add Product
	public void addProduct(Product p) {
		repo.save(p);
	}

	// 2.GetAll products
	public List<Product> getAllProducts() {
		List<Product> products = repo.findAll();
		return products;
	}

	// 3.Get ProductById
	public Product getProduct(int id) {
		Product product = repo.findById(id).get();
		return product;
	}

	// 4.Delete product
	public void deleteProduct(int id) {
		repo.deleteById(id);
	}

	// 5.update product
	public void updateProduct(Product p, int id) {
		Product product = repo.findById(id).get();
		product.setPname(p.getPname());
		product.setPprice(p.getPprice());
		product.setPdescription(p.getPdescription());
		repo.save(product);
	}

	// 6.get product by name
	public Product getProductByName(String name){
		Product product = repo.findByPname(name);
		if(product !=null) {
		return product;
	}
	return null;
	}

}
