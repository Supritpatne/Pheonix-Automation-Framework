package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.database.DatabaseManager;
import com.database.model.CustomerDBModel;

public class CustomerDao {
	
	
	private static final String CUSTOMER_DETAIL_QUERY = """ 
			select * from tr_customer where id = ?
			""";
	
	public static CustomerDBModel getcustomerInfo(int customerId) 
	{
		CustomerDBModel customerDBModel = null ;
		try {
		Connection connection = DatabaseManager.getConnection();
		PreparedStatement  preparedStatement = connection.prepareStatement(CUSTOMER_DETAIL_QUERY);
		preparedStatement.setInt(1, customerId);
		ResultSet resultSet = preparedStatement.executeQuery();
		
		while(resultSet.next())
		{
			int id = resultSet.getInt("id");
			String first_name = resultSet.getString("first_name");
			String last_name = resultSet.getString("last_name");
			String mobile_number = resultSet.getString("mobile_number");
			String mobile_number_alt = resultSet.getString("mobile_number_alt");
			String email_id = resultSet.getString("email_id");
			String email_id_alt = resultSet.getString("email_id_alt");
			int tr_customer_address_id = resultSet.getInt("tr_customer_address_id");
			
			// customerDBModel = new CustomerDBModel(id, first_name, last_name, mobile_number, mobile_number_alt, email_id, email_id_alt, tr_customer_address_id);
			 customerDBModel = new CustomerDBModel(id, first_name, last_name, mobile_number, mobile_number_alt, email_id, email_id_alt, tr_customer_address_id);
			 
		}
		}
		catch(SQLException e)
		{
			System.err.print(e.getMessage());
		}
		return customerDBModel;
		
	}
	
	

}
