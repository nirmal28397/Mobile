package com.Repository;

import java.util.List;
//import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;

import com.Entity.SchoolEntity;

public interface SchoolRepository extends JpaRepository <SchoolEntity,Integer>{
 @Query (value="select*From schooldb.school_entity where name=?1;",nativeQuery=true)
 public List<SchoolEntity>findByName(String a); 
 @Query (value="select*From schooldb.school_entity where age=?1;",nativeQuery=true)
  List<SchoolEntity>findByAge(int a);
 @Query (value="select*from schooldb.school_entity where id=?1;",nativeQuery=true)
 public List<SchoolEntity>findById(int a);
 
 //
// JPQL Query
// @Query("SELECT s FROM SchoolEntity s WHERE s.name = :name")
// Optional<SchoolEntity> findByName1(@Param("name") String name);

}
   