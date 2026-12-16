package com.utils;

import com.api.constant.Role;

public class AuthTokenDemoRunner {

	public static void main(String[] args) {
	
		
		String token = AuthTokenProvider.getToken(Role.FD);
		System.out.println(token);
		

	}

}
