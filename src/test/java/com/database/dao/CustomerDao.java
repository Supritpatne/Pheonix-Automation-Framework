package com.database.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.database.DatabaseManager;
import com.database.model.CustomerDBModel;

public class CustomerDao {
	
	
	private static final String CUSTOMER_DETAIL_QUERY = """ 
			select * from tr_customer where id = 528280
			""";
	
	public static CustomerDBModel getcustomerInfo() throws SQLException
	{
		Connection connection = DatabaseManager.getConnection();
		Statement statement = connection.createStatement();
		ResultSet resultSet = statement.executeQuery(CUSTOMER_DETAIL_QUERY);
		CustomerDBModel customerDBModel = null ;
		while(resultSet.next())
		{
			String first_name = resultSet.getString("first_name");
			String last_name = resultSet.getString("last_name");
			String mobile_number = resultSet.getString("mobile_number");
			String mobile_number_alt = resultSet.getString("mobile_number_alt");
			String email_id = resultSet.getString("email_id");
			String email_id_alt = resultSet.getString("email_id_alt");
			
			 customerDBModel = new CustomerDBModel(first_name, last_name, mobile_number, mobile_number_alt, email_id, email_id_alt);
			
		}
		return customerDBModel;
		
	}
	
	

}
