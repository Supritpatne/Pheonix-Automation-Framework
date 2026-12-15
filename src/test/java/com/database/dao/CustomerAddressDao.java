package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.database.DatabaseManager;
import com.database.model.CustomerAddressDBModel;

public class CustomerAddressDao {
	
	public static final String CUSTOMER_ADDRESS_QUERY = """
			select 
				id,
				flat_number,
				apartment_name,
				street_name,
				landmark,
				area,
				pincode,
				country,
				state 
				from tr_customer_address
				where id= ?
			""";
	
	private CustomerAddressDao()
	{
		
	}
	
	public static CustomerAddressDBModel getCustomerAddress(int customerAddressId)
	{
		CustomerAddressDBModel customerAddressDBModel = null;
		try {
			Connection connection = DatabaseManager.getConnection();
			PreparedStatement statement = connection.prepareStatement(CUSTOMER_ADDRESS_QUERY);
			statement.setInt(1, customerAddressId);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next())
			{
				int id = resultSet.getInt("id");
				String flat_number = resultSet.getString("flat_number");
				String apartment_name = resultSet.getString("apartment_name");
				String street_name = resultSet.getString("street_name");
				String landmark = resultSet.getString("landmark");
				String area = resultSet.getString("area");
				String pincode = resultSet.getString("pincode");
				String country = resultSet.getString("country");
				String state = resultSet.getString("state");
				
				customerAddressDBModel = new CustomerAddressDBModel(id, flat_number, apartment_name, street_name, landmark, area, pincode, country, state);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return customerAddressDBModel;
		
	}
	
	
	

}
