package com.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import com.Entity.SchoolEntity;
import com.Repository.SchoolRepository;

@Repository
public class SchoolDao {
	@Autowired
	SchoolRepository sr;
	public String postAll( List<SchoolEntity>a) { 
		sr.saveAll(a);
		return "SavedSuccessfully";
	}
	public List<SchoolEntity>findByName(String a) {
		return sr.findByName(a);
	}
	public List<SchoolEntity>findByAge(int a) {
		return sr.findByAge(a);
	}
	public List<SchoolEntity> findById(int a) {
		return sr.findById(a);
	}
	
	
}
