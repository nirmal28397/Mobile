package com.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.SchoolEntity;
import com.Exception.AgeNotFoundException;
import com.Exception.IdNotFoundException;
import com.Exception.NameNotFoundException;
import com.service.SchoolService;

@RestController
@RequestMapping(value = "/sch/Api")

public class SchoolController {
	@Autowired
	SchoolService ss;

	@PostMapping(value = "/PostSchoolDetails")
	public String postAll(@RequestBody List<SchoolEntity> a) {
		return ss.postAll(a);
	}

//@GetMapping (value="/getval/{a}")
//// public List<SchoolEntity>get(@PathVariable String a) {
////	return ss.get(a);
////}
///
	@GetMapping(value = "/getexc/{a}")
	public List<SchoolEntity> notfound(@PathVariable String a) throws NameNotFoundException {
		return ss.get(a);
	}
	@GetMapping (value="/getAgeExcep/{a}")
	public List<SchoolEntity>notfound1(@PathVariable int a) throws AgeNotFoundException {
		return ss.get1(a);
	}
	@GetMapping (value="/getIdExcep/{a}")
	public List<SchoolEntity>notfound(@PathVariable int a) throws IdNotFoundException {
		return ss.get2(a);
	} 
	
}
