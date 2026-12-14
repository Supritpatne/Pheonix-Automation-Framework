package com.dataProvider;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.api.request.model.CreateJobPayload;
import com.dataProvider.api.bean.CreateJobBean;
import com.dataProvider.api.bean.UserBean;
import com.database.dao.CreateJobPayloadDataDao;
import com.utils.CSVReaderUtil;
import com.utils.CreateJobBeanMapper;

public class DataProviderUtil {
	
	@DataProvider(name = "LoginAPIDataProvider",parallel = true)
	public static Iterator<UserBean> loginAPIDataProvider()
	{
		return CSVReaderUtil.loadCSV("testData/LoginCred.csv", UserBean.class);
		
		
	}
	
	//Data Provider need to return somethin
	// []
	// [] []
	// Iterator<>
	
	@DataProvider(name = "CreateJobAPIDataProvider", parallel = true)
	public static Iterator<CreateJobPayload> createJobAPIDataProvider()
	{
		Iterator<CreateJobBean> createJobBeanIterator = CSVReaderUtil.loadCSV("testData/CreateJobData.csv", 
				CreateJobBean.class);
		
		List<CreateJobPayload> payloadList = new ArrayList<CreateJobPayload>();
		CreateJobBean tempBean;
		CreateJobPayload tempPayload;
		
		while(createJobBeanIterator.hasNext())
		{
			tempBean = createJobBeanIterator.next();
			tempPayload = CreateJobBeanMapper.mapper(tempBean);
			payloadList.add(tempPayload);
			
		}
			
			return payloadList.iterator();		
	}
	
	@DataProvider(name="CreateJobAPIDBDataProvider", parallel=true)
	public static Iterator<CreateJobPayload> CreateJobAPIDBDataProvider() {
		
		List<CreateJobBean> beanList = CreateJobPayloadDataDao.getCreateJobPayloaddata();
		List<CreateJobPayload> payloadList = new ArrayList<CreateJobPayload>();
		for(CreateJobBean createJobBean:beanList)
		{
			CreateJobPayload payload = CreateJobBeanMapper.mapper(createJobBean);
			payloadList.add(payload);
		}

		return payloadList.iterator();
	}
	

}
