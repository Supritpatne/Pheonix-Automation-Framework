package com.database.model;

import static com.utils.DateTimeUtil.getTimeWithDaysAgo;

import java.sql.SQLException;

import com.api.constant.Model;
import com.api.constant.Product;
import com.api.request.model.CustomerProduct;
import com.database.dao.CustomerProductDao;

public class DemoDaoRunner {

	public static void main(String[] args) throws SQLException {
		
		CustomerProductDBModel customerProductDBModel = CustomerProductDao.getCustomerProduct(528731);
		System.out.println(customerProductDBModel);
		CustomerProduct customerProduct = new CustomerProduct(getTimeWithDaysAgo(10), "19561614927020", "65616080169118", "35051034261604", getTimeWithDaysAgo(10), Product.NEXUS_2.getCode(),
				Model.NEXUS_2_BLUE.getCode());
		
		System.out.println(customerProduct);
		
	}

}
