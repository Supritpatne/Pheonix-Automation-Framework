package com.utils;

import java.util.Iterator;

import com.dataProvider.api.bean.CreateJobBean;

public class Demo {
	
	public static void main (String[] args)
	{
		Iterator<CreateJobBean> iterator = CSVReaderUtil.loadCSV("testData/CreateJobData.csv",CreateJobBean.class);
		
		while(iterator.hasNext())
		{
			System.out.println(iterator.next());
		}
		
	}

}
