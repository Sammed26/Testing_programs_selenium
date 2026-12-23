package com.cjc.web.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.web.crud.model.Student;
import com.cjc.web.crud.serviceI.HomeServiceI;

@RestController
public class HomeController
{
	@Autowired
	HomeServiceI hs;

	// GetAllData

	@GetMapping("/getAll")
	public Iterable<Student> getAllData()
	{
		Iterable<Student> list=hs.getAllData();
		return list;
	}

	@GetMapping("/getSingleData/{uid}")
	public Student getSingleData(@PathVariable("uid") int id)
	{
		Student list=hs.getSingleData(id);
		return list;
	}

	// post 

	@PostMapping("/regData")
	public String regData(@RequestBody Student s)
	{
		hs.saveData(s);
		return "Save Data";
	}

// Put
	@PutMapping("/updateData/{uid}")
	public String regData(@PathVariable("uid") int id,@RequestBody Student s)
	{
		
		hs.saveData(s);
		
		return "Update Data";
	}


	// Delete Data
	
	@DeleteMapping("/deleteData/{id}") 
	public String deleteData(@PathVariable("id") int uid) 
	{ 
		hs.deleteData(uid);
	
	return "Delete Data";
	}
	 









	/*
	 * // Insert new Element
	 * 
	 * @PostMapping("/regData") public String regData(@RequestBody Student s) {
	 * hs.saveData(s); return "Data Insert SuccessFuly"; }
	 * 
	 * // Single Data Retrive
	 * 
	 * @RequestMapping("/log/{uname}/{pass}") public Student
	 * loginCheck(@PathVariable("uname") String un,@PathVariable("pass") String
	 * ps,Model m) { Student s=hs.loginCheck(un,ps); return s;
	 * 
	 * }
	 * 
	 * // Get All Data
	 * 
	 * @GetMapping("/getAllData") public Iterable<Student> loginCheck() {
	 * Iterable<Student> list=hs.getAllData(); return list;
	 * 
	 * } // Delete Data From DB
	 * 
	 * @DeleteMapping("/deleteData/{id}") public String
	 * deleteData(@PathVariable("id") int uid) { hs.deleteData(uid); return
	 * "Deleted Data";
	 * 
	 * }
	 * 
	 * // Put Method or Update/Insert Data
	 * 
	 * @PutMapping("/putData/{id}") public String putData(@PathVariable("id") int
	 * uid,@RequestBody Student s) { if(uid==s.getUid()) { hs.saveData(s); return
	 * "updated Data"; } return "Error ";
	 * 
	 * }
	 * 
	 * 
	 * 
	 * @RequestMapping("/delete") public String deleteData(@RequestParam("uid") int
	 * uid,Model m) { hs.deleteData(uid);
	 * 
	 * Iterable<Student> list=hs.getAllData(); m.addAttribute("data", list); return
	 * "success";
	 * 
	 * }
	 * 
	 * @RequestMapping("/edit") public String editData(@RequestParam("uid") int
	 * uid,Model m) { Student s=hs.editData(uid); m.addAttribute("data", s); return
	 * "edit";
	 * 
	 * }
	 * 
	 * @RequestMapping("/updateData") public String updateData(@ModelAttribute
	 * Student s,Model m) { hs.saveData(s); Iterable<Student> list=hs.getAllData();
	 * m.addAttribute("data", list); return "success";
	 * 
	 * }
	 */



}
