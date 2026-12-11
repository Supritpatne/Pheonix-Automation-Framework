package com.dataProvider;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.dataProvider.api.bean.UserBean;
import com.utils.CSVReaderUtil;

public class DataProviderUtil {
	
	@DataProvider(name = "LoginAPIDataProvider",parallel = true)
	public static Iterator<UserBean> loginAPIDataProvider()
	{
		return CSVReaderUtil.loadCSV("testData/LoginCred.csv");
		
		
	}
	
	//Data Provider need to return somethin
	// []
	// [] []
	// Iterator<>
	
	

}
