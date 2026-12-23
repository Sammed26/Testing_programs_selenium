package com.cjc.web.crud.serviceI;

import com.cjc.web.crud.model.Student;

public interface HomeServiceI {

	public void saveData(Student s);

	public Student loginCheck(String un, String ps);

	public Iterable<Student> getAllData();

	public void deleteData(int uid);

	public Student editData(int uid);
	
	public Student getSingleData(int id);

}
