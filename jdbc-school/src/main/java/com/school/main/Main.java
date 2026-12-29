package com.school.main;

import java.time.LocalDate;

import com.school.config.DBConnection;
import com.school.controller.SchoolController;
import com.school.entity.Student;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SchoolController controller = new SchoolController();

		DBConnection dbConnection = new DBConnection();
		dbConnection.CheckConnection();

		try {

			Student student = new Student(101, "Rahul Sharma", "10th", "Male", LocalDate.of(2010, 5, 15), "Bhopal");

			controller.addStudent(student);

		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

}
