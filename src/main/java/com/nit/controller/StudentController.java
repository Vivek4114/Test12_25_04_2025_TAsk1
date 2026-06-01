package com.nit.controller;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Student;

@RestController
public class StudentController {
	ArrayList<Student> list = new ArrayList<>();
	
	@GetMapping("/student")
	public ResponseEntity<ArrayList<Student>> studentInfo(){
		Student std = new Student(1, "Rahul","Java",88);
		Student std1 = new Student(2, "jagdish","python",88);
		list.add(std);
		list.add(std1);
		return new ResponseEntity<ArrayList<Student>>(list, HttpStatus.OK);
		
	}
	
	@GetMapping("/students/{studentId}")
	public Student getStudentById(@PathVariable Integer studentId) {
		System.out.println("iddddddddddddddddddddddddddd");
		 for(Student student:list) {
			 if(student.getStudentId() == studentId) {
				 return student;
			 }
		 }
		 
		 return null;
	}

}
