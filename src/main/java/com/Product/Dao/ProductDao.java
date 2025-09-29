package com.Product.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Product.Entity.ProductEntity;
import com.Product.Repository.ProductRepository;

@Repository
public class ProductDao {
	@Autowired
	ProductRepository pr;
	public String postValue(List<ProductEntity> a) {
		pr.saveAll(a);
		 return "Saved Successfully";
	}
	
	public List<ProductEntity> getValue() {
		return pr.findAll(); 
	}

}
