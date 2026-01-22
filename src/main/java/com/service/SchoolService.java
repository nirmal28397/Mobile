 package com.service;

import java.util.List;
import org.apache.log4j.*;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Dao.SchoolDao;
import com.Entity.SchoolEntity;
import com.Exception.AgeNotFoundException;
import com.Exception.IdNotFoundException;
import com.Exception.NameNotFoundException;
@Service
public class SchoolService {
		@Autowired
		SchoolDao sd;
		public String postAll ( List<SchoolEntity>a) {
			return sd.postAll(a);
		}
//		public List<SchoolEntity>get(String a) {
//			return sd.findByName(a);
//		}
		public List<SchoolEntity> get(String a) throws NameNotFoundException {
		if(sd.findByName(a)==null || sd.findByName(a).isEmpty()) {
				throw new NameNotFoundException("not found");
			}
				return sd.findByName(a); 
		}
		static Logger l=Logger.getLogger(SchoolService.class);
		static {
			PropertyConfigurator.configure("log4j.properties");
		}
		public List<SchoolEntity>get1(int a) throws AgeNotFoundException {
			l.info("Condition check");
			if(sd.findByAge(a)==null || sd.findByAge(a).isEmpty()) {
				l.warn("AgeNotFound");
			   throw new AgeNotFoundException("Age not Found");
			}
				l.warn("No Exception");
				l.warn(l);
				l.debug("debugged");
		return sd.findByAge(a); 
		}
		public List<SchoolEntity>get2(int a) throws IdNotFoundException {
			if(sd.findById(a)==null ||sd.findById(a).isEmpty()) {
				throw new IdNotFoundException ("Id Not Found");
			}
			return sd.findById(a);
		}
		
}

