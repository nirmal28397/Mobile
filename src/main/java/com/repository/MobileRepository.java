package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.entity.MobileEntity;
public interface MobileRepository extends JpaRepository<MobileEntity,Integer>{
	
	@Query(value="Select * from mobiledb.emptable where price between :a and :b",nativeQuery=true)
	public List<MobileEntity> getval(@Param ("a")int a, @Param("b")int b); 
	@Query (value="Select max(price) from mobiledb.emptable",nativeQuery=true)
	Integer maxPrice();
//	@Query (value="Select * from mobiledb.emptable where brand LIKE '%r%';",nativeQuery=true)
//	public List<MobileEntity>getstr(@Param("a")String a);
	@Query ("SELECT e from MobileEntity e WHERE e.brand LIKE '%r%'")
	public List<MobileEntity>getstr(@Param("a")String a);
	@Query ("select e from MobileEntity e where e.price>2500")
	public List<MobileEntity>getint(@Param("a")int a); 
	
}
