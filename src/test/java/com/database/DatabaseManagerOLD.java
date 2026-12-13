package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.utils.ConfigManager;

public class DatabaseManagerOLD {

	private DatabaseManagerOLD() {

	}

	private static String DB_URL = ConfigManager.getProerty("DB_URL");
	private static String DB_USER_NAME = ConfigManager.getProerty("DB_USER_NAME");
	private static String DB_PASSWORD = ConfigManager.getProerty("DB_PASSWORD");
	private volatile static Connection connection; // Any update happen to this connection 
	// variable all threads will be aware of it !!!

	public static void createConnection() throws SQLException {
		if (connection == null) { // ONLY and only for the first connection reqyest
			synchronized (DatabaseManagerOLD.class) {

				connection = DriverManager.getConnection(DB_URL, DB_USER_NAME, DB_PASSWORD);
				System.out.println(connection);
			}

		}

	}

}
