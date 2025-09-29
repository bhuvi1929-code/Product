package com.Product.Repository;

import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.data.jpa.repository.Query;

import com.Product.Entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
	@Query(value = "SELECT max(price) FROM mobiletable",nativeQuery=true)
	public Integer getMax1();


}
