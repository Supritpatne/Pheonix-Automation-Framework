package com.api.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.request.model.UserCredentials;
import com.utils.Specutil;

import static io.restassured.module.jsv.JsonSchemaValidator.*;

public class LoginAPITest {
	
	private UserCredentials userCredentials;
	@BeforeMethod(description="Create the payload for login API")
	public void setUp()
	{
		 userCredentials = new UserCredentials("iamfd", "password");
	}
	
	
	
	@Test(description="Verify if login api is working for user iamfd", groups= {"api","regression","smoke"})
	public  void loginAPITest() throws IOException
	{
		
		System.out.println("-------------"+(System.getProperty("env")));
		
	//RestAssured code!
		given()
			.spec(Specutil.requestSpec(userCredentials))
		.when()
			.post("login")
		.then()
			.spec(Specutil.responseSpec_OK())
			.body("message",equalTo("Success"))
			.and()
			.body(matchesJsonSchemaInClasspath("response-Schema/LoginResponseSchema.json"));
		
	}

}
