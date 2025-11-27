package com.Gst.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.Gst.Dao.GstDao;
import com.Gst.Entity.GstEntity;

@Service
public class GstService {
	@Autowired
	GstDao gd;
	
	public String postAll (List<GstEntity> a) 
	{
		return gd.postAll(a);
	}
	
	public List<GstEntity> getAll()
	{
		return gd.getAll();
	}
	
	public Integer getTax(Integer a){
		return gd.getTax(a);
	}

}
