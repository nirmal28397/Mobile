package com.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.MobileEntity;
import com.repository.MobileRepository;

@Repository
public class MobileDao {
	
		@Autowired
		MobileRepository mr;
		
		
		public String postMob (List<MobileEntity>e) {
			mr.saveAll(e);
			return "Saved Successfully";
		}
		public List<MobileEntity>get() {
			return mr.findAll();
		}
		public String del(int a) {
			mr.deleteById(a); 
			return "Deleted Succesfully";
		}
		public MobileEntity find(int c) {
			return mr.findById(c).orElse(null);
			
		}
		public String update(int a,MobileEntity me) {
			MobileEntity e=mr.findById(a).get();
			e.setBrand(me.getBrand());
			e.setModel(me.getModel());
			e.setPrice(me.getPrice());
		    mr.save(e);
			return "Update Succesfully";
		}
		public String patch(int a,MobileEntity e) {
			MobileEntity f=mr.findById(a).get();
			mr.save(f);
			return "Patch Succesfully";
			}
		public List<MobileEntity>getval(int a,int b) {
			return mr.getval(a,b); 
		} 
		public int maxPrice() {
			return mr.maxPrice();
		}
		public List<MobileEntity>getstr(String a) {
			return mr.getstr(a);
		}
		public List<MobileEntity>get1(int a) {
			return mr.getint(a);
		}
		  

}
