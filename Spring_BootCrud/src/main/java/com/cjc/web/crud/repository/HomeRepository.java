package com.cjc.web.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.cjc.web.crud.model.Student;

@Repository
public interface HomeRepository extends CrudRepository<Student, Integer>
{

	public Student findAllByUnameAndPassword(String un,String ps);
	
	
	public Student findAllByUid(int uid);
	
}
