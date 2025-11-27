package com.Gst.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Gst.Entity.GstEntity;

public interface GstRepository extends JpaRepository<GstEntity,Integer> {
	
	@Query (value="SELECT taxpercentage FROM gstdb.gst_table where hsncode=?1 ",nativeQuery=true)
	public Integer getTax(Integer a);

}
