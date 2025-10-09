package com.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Entity.SchoolEntity;

public interface SchoolRepository extends JpaRepository <SchoolEntity,Integer>{
 @Query (value="select*From schooldb.school_entity where name=?;",nativeQuery=true)
 public List<SchoolEntity>findByName(String a); 
 @Query (value="select*From schooldb.school_entity where age=?;",nativeQuery=true)
 public List<SchoolEntity>findByAge(int a);
 @Query (value="select*from schooldb.school_entity where id=?;",nativeQuery=true)
 public List<SchoolEntity>findById(int a);
}
