package com.utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

	private ConfigManager()
	{
		
	}
	
	private static Properties prop = new Properties();
	private static String path = "config/config.properties";
	private static String env;

	static {

//		File configProp = new File(System.getProperty("user.dir") + File.separator+"src"+File.separator+"test"+File.separator+"resources"+File.separator+"config"+File.separator+"config.properties");
//
//		FileReader fileReader = null;
		env = System.getProperty("env","qa");
		env = env.toLowerCase().trim();
		
		switch(env)
		{
		case "dev" -> path = "config/config.dev.properties";
			
		
		case "qa"  -> 	path = "config/config.qa.properties";
		
		case"uat" -> path = "config/config.uat.properties";

		default -> path = "config/config.properties";
		
		
		}
		InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
		
		if(input == null)
		{
			throw new RuntimeException("Cannot find the file at the path "+path);
		}
		

		try {
			prop.load(input);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static String getProerty(String key) {

		return prop.getProperty(key);

	}

}
