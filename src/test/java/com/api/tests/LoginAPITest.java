package com.api.tests;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.request.model.UserCredentials;
import com.api.services.AuthService;
import com.utils.Specutil;

import io.restassured.response.Response;

public class LoginAPITest {
	
	private UserCredentials userCredentials;
	private AuthService authService;
	
	
	@BeforeMethod(description = "Create the Payload for the Login API")
	public void setup()
	{
		userCredentials = new UserCredentials("iamfd","password");
		 authService = new AuthService();
	}
	
	

	@Test(description="Verify if login api is working for user iamfd", 
			groups= {"api","regression","smoke"} )
			
	public  void loginAPITest() 
	{
		
		System.out.println("-------------"+(System.getProperty("env")));
		
	//RestAssured code!
		 authService.login(userCredentials)
		.then()
			.spec(Specutil.responseSpec_OK())
			.body("message",equalTo("Success"))
			.and()
			.body(matchesJsonSchemaInClasspath("response-Schema/LoginResponseSchema.json"));
		
	}
	
	
	
}
