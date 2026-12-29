
package com.school.config;

import io.github.cdimascio.dotenv.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

	private static final Dotenv dotenv = Dotenv.configure().directory("./").ignoreIfMissing().load();

	Connection connection = null;

	String connectionURL = "jdbc:postgresql://" + dotenv.get("DB_HOST") + ":" + dotenv.get("DB_PORT") + "/"
			+ dotenv.get("DB_NAME");

	public void CheckConnection() {
		try {
			connection = DriverManager.getConnection(connectionURL, dotenv.get("DB_USERNAME"),
					dotenv.get("DB_PASSWORD"));

			Statement statement = connection.createStatement();

			ResultSet resultSet = statement.executeQuery("SELECT current_database(), current_user, version()");

			if (resultSet.next()) {
				System.out.println("Database Connected Successfully");
				System.out.println("database = " + resultSet.getString(1));
				System.out.println("user     = " + resultSet.getString(2));
				System.out.println("version  = " + resultSet.getString(3));
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			closeConnection();
		}

	}

	public void closeConnection() {
		try {
			connection.close();
			System.out.println("Database Connection Closed");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public Connection getConnection() throws SQLException {

		return DriverManager.getConnection(connectionURL, dotenv.get("DB_USERNAME"), dotenv.get("DB_PASSWORD"));
	}

}
