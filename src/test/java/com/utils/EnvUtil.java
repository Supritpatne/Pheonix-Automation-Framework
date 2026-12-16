package com.utils;

import io.github.cdimascio.dotenv.Dotenv;

public class EnvUtil {
	
	public static Dotenv dotenv;
	static {
		
		dotenv = Dotenv.load();
		
	}
	
	private EnvUtil()
	{
		
	}
	
	
	public static String getValue(String varname)
	{
		return dotenv.get(varname);
	}

}
