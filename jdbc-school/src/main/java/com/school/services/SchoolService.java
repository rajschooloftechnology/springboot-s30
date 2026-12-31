package com.school.services;

import java.sql.SQLException;

import com.school.entity.Student;
import com.school.repository.SchoolRepository;

public class SchoolService {

	private final SchoolRepository repository = new SchoolRepository();

	public boolean addStudentService(Student student) throws SQLException {

		if (student.getAdm_no() <= 0) {
			throw new IllegalArgumentException("Invalid student ID");
		}

		if (student.getFullname() == null || student.getFullname().isBlank()) {
			throw new IllegalArgumentException("Student name is required");
		}

		if (student.getAddress() == null || student.getAddress().isBlank()) {
			throw new IllegalArgumentException("Student Address is required");
		}

		if (student.getDob() == null) {
			throw new IllegalArgumentException("Date of birth is required");
		}

		int age = java.time.Period.between(student.getDob(), java.time.LocalDate.now()).getYears();

		if (age < 6) {
			throw new IllegalArgumentException(
					"Student age must be greater than or equal to 6 years. Current age: " + age);

		}

		return repository.saveStudent(student);
	}

}
