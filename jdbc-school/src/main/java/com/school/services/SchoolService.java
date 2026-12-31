
package com.school.services;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import com.school.entity.Student;
import com.school.repository.SchoolRepository;

public class SchoolService {

	private final SchoolRepository repository = new SchoolRepository();

	// 1. Add Student Service
	public boolean addStudentService(Student student) throws SQLException {

		validateStudent(student);

		return repository.saveStudent(student);
	}

	// 2. View Student By Admission Number Service
	public Student viewStudentByAdmNoService(int adm_no) throws SQLException {

		if (adm_no <= 0) {
			throw new IllegalArgumentException("Invalid student Admission Number");
		}

		return repository.ViewStudentByAdmNo(adm_no);
	}

	// 3. Update Student Service
	public boolean updateStudentService(Student student) throws SQLException {

		validateStudent(student);

		return repository.updateStudentByID(student);
	}

	// 4. Delete Student Service
	public boolean deleteStudentByAdmNoService(int adm_no) throws SQLException {

		if (adm_no <= 0) {
			throw new IllegalArgumentException("Invalid student Admission Number");
		}

		return repository.deleteStudentByAdmNo(adm_no);
	}

	// 5. View All Students Service
	public List<Student> viewAllStudentsService() throws SQLException {

		return repository.ViewAllStudents();
	}

	// Common Student Validation
	private void validateStudent(Student student) {

		if (student == null) {
			throw new IllegalArgumentException("Student details cannot be null");
		}

		if (student.getAdm_no() <= 0) {
			throw new IllegalArgumentException("Invalid student Admission Number");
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

		if (student.getDob().isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("Date of birth cannot be in the future");
		}

		int age = Period.between(student.getDob(), LocalDate.now()).getYears();

		if (age < 6) {
			throw new IllegalArgumentException(
					"Student age must be greater than or equal to 6 years. Current age: " + age);
		}

		if (student.getGrade() == null || student.getGrade().isBlank()) {

			throw new IllegalArgumentException("Student grade is required");
		}

		if (student.getGender() == null || student.getGender().isBlank()) {

			throw new IllegalArgumentException("Student gender is required");
		}
	}

}
