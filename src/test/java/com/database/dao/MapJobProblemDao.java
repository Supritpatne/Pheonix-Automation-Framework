package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.database.DatabaseManager;
import com.database.model.MapJobProblemModel;

public class MapJobProblemDao {
	
	private static final String PROBLEM_QUERY = """
			select * from map_job_problem mjp  where mjp.tr_job_head_id =?;
			""";
	
	private MapJobProblemDao()
	{
		
	}
	
	
	public static MapJobProblemModel getProblemDetails(int tr_job_head_id)
	{
		MapJobProblemModel mapJobProblemModel = null;
		
		try {
			Connection connection = DatabaseManager.getConnection();
			PreparedStatement statement = connection.prepareStatement(PROBLEM_QUERY);
			statement.setInt(1, tr_job_head_id);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next())
			{
				int id = resultSet.getInt("id");
				int tr_job_head_id1 = resultSet.getInt("tr_job_head_id");
				int mst_problem_id = resultSet.getInt("mst_problem_id");
				String  remark = resultSet.getString("remark");
				
				 mapJobProblemModel = new MapJobProblemModel(id, tr_job_head_id1, mst_problem_id, remark);
				
			}
			
		} 
		catch (SQLException e) {
			// TODO Auto-generated catch block
			System.err.print(e.getMessage());
		}
		
		return mapJobProblemModel;
		
	}
	
	

}
