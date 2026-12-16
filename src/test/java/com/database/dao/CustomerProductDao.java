package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.database.DatabaseManager;
import com.database.model.CustomerProductDBModel;

public class CustomerProductDao {
	
	private static final String CUSTOMER_PRODUCT_QUERY = """
					
				select * from tr_customer_product where id = ?;			
			
			""";
	
	private CustomerProductDao()
	{
		
	}
	
	
	public static CustomerProductDBModel getCustomerProduct(int tr_customer_product_id)
	{
		CustomerProductDBModel customerProductDBModel = null;
		try {
			Connection connection = DatabaseManager.getConnection();
			PreparedStatement statement = connection.prepareStatement(CUSTOMER_PRODUCT_QUERY);
			 statement.setInt(1, tr_customer_product_id);
			 ResultSet resultSet =statement.executeQuery();
			
			 while(resultSet.next())
			 {
				 
				 int id = resultSet.getInt("id");
				 int tr_customer_id = resultSet.getInt("tr_customer_id");
				 int mst_model_id = resultSet.getInt("mst_model_id");
				 String dop = resultSet.getString("dop");
				 String popurl = resultSet.getString("popurl");
				 String imei2 = resultSet.getString("imei2");
				 String imei1 = resultSet.getString("imei1");
				 String serial_number = resultSet.getString("serial_number");
				 
				 
				 
				 customerProductDBModel = new CustomerProductDBModel(id, tr_customer_id, mst_model_id, dop, popurl, imei2, imei1, serial_number);
				 
			 }
			
			
			
		} catch (SQLException e) {
			
			System.err.print(e.getMessage());
		}
		
		return customerProductDBModel;
		
	}
	
	

}
