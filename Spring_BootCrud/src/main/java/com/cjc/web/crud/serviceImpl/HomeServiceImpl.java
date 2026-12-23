package com.cjc.web.crud.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.web.crud.model.Student;
import com.cjc.web.crud.repository.HomeRepository;
import com.cjc.web.crud.serviceI.HomeServiceI;

@Service
public class HomeServiceImpl implements HomeServiceI
{
	
	@Autowired
	HomeRepository hr;

	@Override
	public void saveData(Student s) 
	{
		hr.save(s);
			
	}

	@Override
	public Student loginCheck(String un, String ps) {
		
		return hr.findAllByUnameAndPassword(un, ps);
	}

	@Override
	public Iterable<Student> getAllData() {
		
		return hr.findAll();
	}

	@Override
	public void deleteData(int uid) {
		
		hr.deleteById(uid);
		
	}

	@Override
	public Student editData(int uid) {
		
		return hr.findAllByUid(uid);
	}

	@Override
	public Student getSingleData(int id) {
		
		return hr.findAllByUid(id);
	}

}
