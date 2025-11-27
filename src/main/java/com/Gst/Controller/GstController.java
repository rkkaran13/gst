package com.Gst.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Gst.Entity.GstEntity;
import com.Gst.Service.GstService;

@RestController

public class GstController {
	@Autowired
	GstService gs;
	
	@GetMapping(value="/postAll")
	public String postAll (@RequestBody List<GstEntity> a) 
	{
		return gs.postAll(a);
	}
	
	@GetMapping(value="/getAll")
	public List<GstEntity> getAll()
	{
		return gs.getAll();
	}
	
	@GetMapping(value="/getTax/{a}")
	public Integer getTax(@PathVariable Integer a){
		return gs.getTax(a);
	}

}
