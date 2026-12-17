package com.api.services;

import static io.restassured.RestAssured.given;

import com.api.request.model.UserCredentials;
import com.utils.Specutil;

import io.restassured.response.Response;

public class AuthService {
	
	private static final String LOGIN_ENDPOINT = "login";
	
	public Response login(UserCredentials userCredentials)
	{
		Response response = given()
								.spec(Specutil.requestSpec(userCredentials))
							.when()
								.post(LOGIN_ENDPOINT);
			
		return response;
	
	}
	

}
