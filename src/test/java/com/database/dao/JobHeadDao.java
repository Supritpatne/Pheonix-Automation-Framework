package com.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.database.DatabaseManager;
import com.database.model.JobHeadModel;

public class JobHeadDao {

	private static final String JOB_HEAD_QUERY = """
			select * from tr_job_head where tr_customer_id = ?;
			""";

	private JobHeadDao() {

	}

	public static JobHeadModel getDataFromJobHead(int tr_customer_id) {
		JobHeadModel jobHeadModel = null;

		try {
			Connection connection = DatabaseManager.getConnection();
			PreparedStatement statement = connection.prepareStatement(JOB_HEAD_QUERY);
			statement.setInt(1, tr_customer_id);
			ResultSet resultSet = statement.executeQuery();

			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				String job_number = resultSet.getString("job_number");
				int tr_customer_id1 = resultSet.getInt("tr_customer_id");
				int tr_customer_product_id = resultSet.getInt("tr_customer_product_id");
				int mst_service_location_id = resultSet.getInt("mst_service_location_id");
				int mst_platform_id = resultSet.getInt("mst_platform_id");
				int mst_warrenty_status_id = resultSet.getInt("mst_warrenty_status_id");
				int mst_oem_id = resultSet.getInt("mst_oem_id");

				jobHeadModel = new JobHeadModel(id, job_number, tr_customer_id1, tr_customer_product_id,
						mst_service_location_id, mst_platform_id, mst_warrenty_status_id, mst_oem_id);

			}

		} 
		catch (SQLException e) {

			System.err.print(e.getMessage());
		}
		
		return jobHeadModel;

	}

}
