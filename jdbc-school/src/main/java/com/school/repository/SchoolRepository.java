package com.school.repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

import com.school.config.DBConnection;
import com.school.entity.Student;

public class SchoolRepository {

	DBConnection dbConnection = new DBConnection();

	public boolean saveStudent(Student student) {

		String SQL = "Insert into students (adm_no, fullname, grade, gender, dob, address) values (?,?,?,?,?,?)";

		try (Connection con = dbConnection.getConnection();
				PreparedStatement preparedStatement = con.prepareStatement(SQL);) {

			preparedStatement.setInt(1, student.getAdm_no());
			preparedStatement.setString(2, student.getFullname());
			preparedStatement.setString(3, student.getGrade());
			preparedStatement.setString(4, student.getGender());
			preparedStatement.setDate(5, student.getDob() == null ? null : Date.valueOf(student.getDob()));
			preparedStatement.setString(6, student.getAddress());

			return preparedStatement.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;

	}

}
