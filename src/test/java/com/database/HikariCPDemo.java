package com.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.utils.ConfigManager;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class HikariCPDemo {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		
		HikariConfig hicariConfig = new HikariConfig();
		hicariConfig.setJdbcUrl(ConfigManager.getProerty("DB_URL"));
		hicariConfig.setUsername(ConfigManager.getProerty("DB_USER_NAME"));
		hicariConfig.setPassword(ConfigManager.getProerty("DB_PASSWORD"));
		hicariConfig.setMaximumPoolSize(10);
		hicariConfig.setMinimumIdle(2); 
		hicariConfig.setConnectionTimeout(10000);
		hicariConfig.setIdleTimeout(10000);
		hicariConfig.setMaxLifetime(1800000);
		hicariConfig.setPoolName("Pheonix Test Automation Framework Pool");
		
		
		HikariDataSource ds = new HikariDataSource(hicariConfig);
		Connection connection = ds.getConnection();
		System.out.println(connection);
		
		Statement statement = connection.createStatement();
		ResultSet rs = statement.executeQuery("select first_name, last_name, mobile_number from tr_customer");
		
		while(rs.next())
		{
			System.out.println(rs.getString("first_name")+" "+rs.getString("last_name")+" "+rs.getString("mobile_number"));
			
		}
		ds.close();
		
		
		
	}

}
