package com.Productgst.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Productgst.Entity.ProductgstEntity;

public interface ProductgstRepository extends JpaRepository<ProductgstEntity,Integer> {
	

}
