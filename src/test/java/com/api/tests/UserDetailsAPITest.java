package com.api.tests;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.services.UserService;
import com.utils.Specutil;

public class UserDetailsAPITest {
	
	private UserService userService ;
	@BeforeMethod(description = "Setting up the UserService instance")
	public void setup()
	{
		 userService = new UserService();
	}
	
	
	@Test(description="verify the usercredential API response is shown correctly",groups= {"api","smoke","regression"})
	public void userDetailsAPITest() throws IOException
	{	
		 userService.userDetails(Role.FD)
		.then()
		.spec(Specutil.responseSpec_OK())
		.body(matchesJsonSchemaInClasspath("response-Schema/UserDetailsResponseSchema.json"));
		
	}
	
	
	

}
