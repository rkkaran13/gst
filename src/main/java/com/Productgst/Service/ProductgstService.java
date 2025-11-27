package com.Productgst.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Productgst.Dao.ProductgstDao;
import com.Productgst.Entity.ProductgstEntity;

@Service
public class ProductgstService {
	@Autowired
	ProductgstDao pd;
	
	public String postAll(List<ProductgstEntity> x)
	{
		return pd.postAll(x);
	}

}
