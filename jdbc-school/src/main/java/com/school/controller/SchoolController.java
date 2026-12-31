
package com.school.controller;

import java.sql.SQLException;
import java.util.List;

import com.school.entity.Student;
import com.school.services.SchoolService;

public class SchoolController {

	private final SchoolService service = new SchoolService();

	// 1. Add Student Controller
	public void addStudentController(Student student) throws SQLException {

		boolean result = service.addStudentService(student);

		System.out.println(result ? "Student added successfully" : "Student could not be added");
	}

	// 2. View Student By Admission Number Controller
	public void viewStudentByAdmNoController(int adm_no) throws SQLException {

		Student student = service.viewStudentByAdmNoService(adm_no);

		if (student != null) {
			System.out.println("\nStudent Details:");
			System.out.println(student);
		} else {
			System.out.println("Student not found!");
		}
	}

	// 3. Update Student Controller
	public void updateStudentByIdController(Student student) throws SQLException {

		boolean result = service.updateStudentService(student);

		System.out.println(result ? "Student updated successfully" : "Student could not be updated");
	}

	// 4. Delete Student Controller
	public void deleteStudentByAdmNoController(int adm_no) throws SQLException {

		boolean result = service.deleteStudentByAdmNoService(adm_no);

		System.out.println(result ? "Student deleted successfully" : "Student could not be deleted");
	}

	// 5. View All Students Controller
	public void viewAllStudentsController() throws SQLException {

		List<Student> students = service.viewAllStudentsService();

		if (students.isEmpty()) {

			System.out.println("No student records found!");

		} else {

			System.out.println("\n========== ALL STUDENTS ==========");

			for (Student student : students) {
				System.out.println(student);
			}

			System.out.println("==================================");
			System.out.println("Total Students: " + students.size());
		}
	}

	// 6. Get Students by ID
	public Student getStudentByAdmNo(int adm_no) throws SQLException {

		return service.viewStudentByAdmNoService(adm_no);
	}
}
