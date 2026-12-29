package com.school.entity;

import java.time.LocalDate;

public class Student {
	
	private int adm_no;
	private String fullname;
	private String grade;
	private String gender;
	private LocalDate dob;
	private String address;
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Student(int adm_no, String fullname, String grade, String gender, LocalDate dob, String address) {
		super();
		this.adm_no = adm_no;
		this.fullname = fullname;
		this.grade = grade;
		this.gender = gender;
		this.dob = dob;
		this.address = address;
	}

	public int getAdm_no() {
		return adm_no;
	}

	public void setAdm_no(int adm_no) {
		this.adm_no = adm_no;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Student [adm_no=" + adm_no + ", fullname=" + fullname + ", grade=" + grade + ", gender=" + gender
				+ ", dob=" + dob + ", address=" + address + "]";
	}
	
	
	
}
