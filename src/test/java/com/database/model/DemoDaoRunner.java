package com.database.model;

import java.sql.SQLException;

import com.database.dao.MapJobProblemDao;

public class DemoDaoRunner {

	public static void main(String[] args) throws SQLException {
		
		MapJobProblemModel mapJobProblemModel =  MapJobProblemDao.getProblemDetails(0);
		
		
	}

}
