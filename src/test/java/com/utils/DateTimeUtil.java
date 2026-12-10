package com.utils;

public class DateTimeUtil {
	
	private DateTimeUtil()
	{
		
	}
	
	public static String getTimeWithDaysAgo(int days)
	{
		
			  return  java.time.Instant.now().minus(10, java.time.temporal.ChronoUnit.DAYS).toString();
	}

}
