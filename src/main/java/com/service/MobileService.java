package com.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Dao.MobileDao;
import com.entity.MobileEntity;

@Service

public class MobileService {
	@Autowired
	MobileDao md;
	public String postMob (List<MobileEntity> e) {
		return md.postMob(e);
	}
	public List<MobileEntity>get() {
		return md.get();
				}
	public String del(int a) {
		return md.del(a);
	}
	public MobileEntity find(int c) {
		return md.find(c);
	}
	public String update ( int a,MobileEntity e) {
		return md.update(a,e);
	}
	public String patch(int a,MobileEntity e) {
		return md.patch(a,e);
	}
	public List<MobileEntity>getval(int a,int b) {
		return md.getval(a,b);
	}
	public int maxPrice() {
		return md.maxPrice();
	}
	
	public List<MobileEntity>getstr(String a) {
		return md.getstr(a);
	}
	public List<MobileEntity>get1(int a) {
		return md.get1(a); 
	}
	
	public Optional<Integer> getM(Integer a) {
		
		return md.get().stream().map(x->x.getPrice()).max(null);
	} 
	

}
