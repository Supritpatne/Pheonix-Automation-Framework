package com.database.model;

import java.sql.SQLException;

import com.database.dao.CustomerDao;

public class DemoDaoRunner {

	public static void main(String[] args) throws SQLException {
		
		CustomerDBModel customerDBData = CustomerDao.getcustomerInfo();
		System.out.println(customerDBData);
		System.out.println(customerDBData.first_name());
		System.out.println(customerDBData.last_name());
		System.out.println(customerDBData.email_id());
		
	}

}
