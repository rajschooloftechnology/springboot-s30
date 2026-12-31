
package com.school.repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.school.config.DBConnection;
import com.school.entity.Student;

public class SchoolRepository {

	DBConnection dbConnection = new DBConnection();

	// 1. Save Single Student
	public boolean saveStudent(Student student) {

		String SQL = """
				INSERT INTO students
				(adm_no, fullname, grade, gender, dob, address)
				VALUES (?, ?, ?, ?, ?, ?)
				""";

		try (Connection con = dbConnection.getConnection(); PreparedStatement ps = con.prepareStatement(SQL)) {

			ps.setInt(1, student.getAdm_no());
			ps.setString(2, student.getFullname());
			ps.setString(3, student.getGrade());
			ps.setString(4, student.getGender());
			ps.setDate(5, student.getDob() == null ? null : Date.valueOf(student.getDob()));
			ps.setString(6, student.getAddress());

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	// 2. View Student By Admission Number
	public Student ViewStudentByAdmNo(int adm_no) {

		String SQL = """
				SELECT *
				FROM students
				WHERE adm_no = ?
				""";

		try (Connection con = dbConnection.getConnection(); PreparedStatement ps = con.prepareStatement(SQL)) {

			ps.setInt(1, adm_no);

			try (ResultSet rs = ps.executeQuery()) {

				if (rs.next()) {

					Student student = new Student(rs.getInt("adm_no"), rs.getString("fullname"), rs.getString("grade"),
							rs.getString("gender"), rs.getDate("dob") == null ? null : rs.getDate("dob").toLocalDate(),
							rs.getString("address"));

					return student;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}

	// 3. Update Student By Admission Number
	public boolean updateStudentByID(Student student) {

		String SQL = """
				UPDATE students
				SET fullname = ?,
				    grade = ?,
				    gender = ?,
				    dob = ?,
				    address = ?
				WHERE adm_no = ?
				""";

		try (Connection con = dbConnection.getConnection(); PreparedStatement ps = con.prepareStatement(SQL)) {

			ps.setString(1, student.getFullname());
			ps.setString(2, student.getGrade());
			ps.setString(3, student.getGender());
			ps.setDate(4, student.getDob() == null ? null : Date.valueOf(student.getDob()));
			ps.setString(5, student.getAddress());
			ps.setInt(6, student.getAdm_no());

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	// 4. Delete Student By Admission Number
	public boolean deleteStudentByAdmNo(int adm_no) {

		String SQL = """
				DELETE FROM students
				WHERE adm_no = ?
				""";

		try (Connection con = dbConnection.getConnection(); PreparedStatement ps = con.prepareStatement(SQL)) {

			ps.setInt(1, adm_no);

			return ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	// 5. View All Students
	public List<Student> ViewAllStudents() {

		List<Student> students = new ArrayList<>();

		String SQL = """
				SELECT *
				FROM students
				ORDER BY adm_no
				""";

		try (Connection con = dbConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(SQL);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Student student = new Student(rs.getInt("adm_no"), rs.getString("fullname"), rs.getString("grade"),
						rs.getString("gender"), rs.getDate("dob") == null ? null : rs.getDate("dob").toLocalDate(),
						rs.getString("address"));

				students.add(student);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return students;
	}

}
