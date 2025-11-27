package com.Productgst.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Productgst.Entity.ProductgstEntity;
import com.Productgst.Repository.ProductgstRepository;

@Repository
public class ProductgstDao {
	@Autowired
	ProductgstRepository pr;
	
	public String postAll(List<ProductgstEntity> x)
	{
		pr.saveAll(x);
		return "Saved Sucessfully";
	}

}
