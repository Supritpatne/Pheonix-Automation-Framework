package com.api.constant;

public enum OEM {
	
	GOODLE(1),
	APPLE(2);
	
	int code;
	private OEM(int code)
	{
		this.code=code;
	}
	
	public int getCode()
	{
		return code;
	}
	

}
