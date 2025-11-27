package com.Productgst.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.Productgst.Entity.ProductgstEntity;
import com.Productgst.Service.ProductgstService;

@RestController
public class ProductgstController {
	@Autowired
	RestTemplate rt;
	@Autowired
	ProductgstService ps;
	
	@PostMapping(value="/postAllPrice")
	
	public String postAll(){
		String url1 = "http://localhost:8087/getAll";
		String url2 = "http://localhost:8088/getTax/";
		
		List<ProductgstEntity> x = rt.exchange(url1, HttpMethod.GET,null,new ParameterizedTypeReference<List<ProductgstEntity>>(){}).getBody();
		
		x.forEach(y->{
			
			int b = rt.exchange(url2+y.getHsncode(), HttpMethod.GET,null,Integer.class).getBody();
			y.setTotalprice(y.getPrice()+y.getPrice()*b/100);
			
			
		});
		
		return ps.postAll(x);


}
}
