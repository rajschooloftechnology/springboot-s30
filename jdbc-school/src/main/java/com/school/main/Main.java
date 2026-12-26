package com.school.main;

import com.school.config.DBConnection;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		DBConnection dbConnection = new DBConnection();
		dbConnection.getConnection();

	}

}
