package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.MobileEntity;
import com.service.MobileService;

@RestController
@RequestMapping(value = "/Api")

public class MobileController {
	@Autowired
	MobileService ms;

	@PostMapping(value = "/postValue")
	public String postMob(@RequestBody List<MobileEntity> e) {
		return ms.postMob(e);
	}

	@GetMapping(value = "/getValue")
	public List<MobileEntity> get() {
		return ms.get();
	} 

	@DeleteMapping(value = "/delValue/{a}")
	public String del(@PathVariable int a) {
		return ms.del(a);
	}   

	@GetMapping(value = "/findValue/{c}")
	public MobileEntity find(@PathVariable int c) {
		return ms.find(c);
	}

	@PutMapping(value = "putValue/{id}")
	public String update(@PathVariable int id, @RequestBody MobileEntity e) {
		return ms.update(id, e);
	}

	@PatchMapping(value = "patchvalue/{a}")
	public String patch(@PathVariable int a, @RequestBody MobileEntity e) {
		return ms.patch(a, e);
	}

	@GetMapping(value = "/maxValue")
	public int maxPrice() {
		return ms.maxPrice();

	}

	@GetMapping(value = "/getmax/{a}/{b}")
	public List<MobileEntity> getval(@PathVariable int a, @PathVariable int b) {
		return ms.getval(a, b);
	}

	@GetMapping(value = "/getChar/{a}")
	public List<MobileEntity> getstr(@PathVariable String a) {
		return ms.getstr(a);
	}
 
	@GetMapping(value = "/getInteger/{a}")
	public List<MobileEntity> get1(@PathVariable int a) {
		return ms.get1(a);
	}

//	@GetMapping(value = "/getMax/")
//	public int getM() {
//		return ms.getM();
//	}
}
