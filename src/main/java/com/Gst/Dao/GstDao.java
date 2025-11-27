package com.Gst.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import com.Gst.Entity.GstEntity;
import com.Gst.Repository.GstRepository;

@Repository
public class GstDao {
	@Autowired
	GstRepository gr;
	
	public String postAll ( List<GstEntity> a) 
	{
		 gr.saveAll(a);
		 
		 return "Saved Sucessfully";
	}
	
	public List<GstEntity> getAll()
	{
		return gr.findAll();
	}
	
	public Integer getTax(Integer a){
		return gr.getTax(a);
	}

}
