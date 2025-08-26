package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.service.studentservice;
import com.example.structure.student;

@RestController
public class studentcontroller {
	
	@GetMapping(value="/sahityaaaa/{id}")
	public String any(@PathVariable String id) {
		return "thank youuu  "+id;
	}
	
	
	@PostMapping(value="/student_sahitya")
	public String retrievedata(@RequestBody student s) {
		
		System.out.println("name:"+s.getName());
		String name = s.getName();
		Integer size = s.getName().length();
		return "length of name : "+name+" is " +String.valueOf(size);
	}
	
	@PutMapping(value="student_id/{id}")
	public String putdata(@PathVariable("id") String abc) {
		
		return "data "+abc+" has been put in db"; 
	}
	
	@DeleteMapping(value="del_studentdata/{name}")
	public String deldata(@PathVariable("name") String x) {
		return "data "+x+" has been deleted from db";
	}
	
	@Autowired
	studentservice ss;
	
	@GetMapping(value="addstudentname/{name}")
	public List<String> add(@PathVariable("name") String qwerty) {
		return ss.addname(qwerty);
	}
		
	
	

}
