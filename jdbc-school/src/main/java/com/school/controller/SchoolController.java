package com.school.controller;

import java.sql.SQLException;

import com.school.entity.Student;
import com.school.services.SchoolService;

public class SchoolController {

	private final SchoolService service = new SchoolService();

	public void addStudent(Student student) throws SQLException {

		boolean result = service.addStudentService(student);

		System.out.println(result ? "Student added successfully" : "Student could not be added");
	}
}
