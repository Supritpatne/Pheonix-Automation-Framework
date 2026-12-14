package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.utils.ConfigManager;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DatabaseManager {

	private DatabaseManager() {

	}

	private static String DB_URL = ConfigManager.getProerty("DB_URL");
	private static String DB_USER_NAME = ConfigManager.getProerty("DB_USER_NAME");
	private static String DB_PASSWORD = ConfigManager.getProerty("DB_PASSWORD");
	private static int MAX_POOLSIZE = Integer.parseInt(ConfigManager.getProerty("MAX_POOL_SIZE"));
	private static int MIN_IDLE_COUNT = Integer.parseInt(ConfigManager.getProerty("MIN_IDLE_COUNT"));
	private static int CONNECTION_TIME_OUT_IN_SECS = Integer.parseInt(ConfigManager.getProerty("CONNECTION_TIME_OUT_IN_SECS"));
	private static int IDLE_TIME_OUT_SECS = Integer.parseInt(ConfigManager.getProerty("IDLE_TIME_OUT_SECS"));
	private static int MAX_LIFT_TIME_IN_MIN = Integer.parseInt(ConfigManager.getProerty("MAX_LIFT_TIME_IN_MIN"));
	private static String HIKARI_CP_POOL = ConfigManager.getProerty("HIKARI_CP_POOL");
	
	private static HikariConfig hikariConfig;
	private volatile static HikariDataSource hikariDataSource;
	
	
	
	private static Connection connection; // Any update happen to this connection 
	// variable all threads will be aware of it !!!

	private static void initializepool() throws SQLException {
		if (hikariDataSource == null) { // ONLY and only for the first connection reqyest
			synchronized (DatabaseManager.class) {
				if(hikariDataSource == null) {
					
					HikariConfig hicariConfig = new HikariConfig();
					hicariConfig.setJdbcUrl(DB_URL);
					hicariConfig.setUsername(DB_USER_NAME);
					hicariConfig.setPassword(DB_PASSWORD);
					hicariConfig.setMaximumPoolSize(MAX_POOLSIZE);
					hicariConfig.setMinimumIdle(MIN_IDLE_COUNT); 
					hicariConfig.setConnectionTimeout(CONNECTION_TIME_OUT_IN_SECS*1000);
					hicariConfig.setIdleTimeout(IDLE_TIME_OUT_SECS*1000);
					hicariConfig.setMaxLifetime(MAX_LIFT_TIME_IN_MIN*60*1000);
					hicariConfig.setPoolName("Pheonix Test Automation Framework Pool");
				
					hikariDataSource = new HikariDataSource(hicariConfig);
					
				}
			}

		}

	}
	
	public static Connection getConnection() throws SQLException
	{
		
		Connection connection = null;
		
		if(hikariDataSource == null) {
			initializepool(); //Automatic Initialization HIKARI DTA Source 
			}
		else if(hikariDataSource.isClosed())
		{
			throw new SQLException("HIKARI DATA SOURCE IS CLOSED");
		}
		
			connection = hikariDataSource.getConnection();
			
			return connection;
		
	}
	
	
	

}
