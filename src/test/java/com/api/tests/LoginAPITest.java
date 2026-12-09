package com.api.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import java.io.IOException;

import org.testng.annotations.Test;

import com.api.testscom.api.pojo.UserCredentials;
import com.utils.Specutil;

import static com.utils.ConfigManager.*;

import  io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;

public class LoginAPITest {
	
	
	@Test
	public  void loginAPITest() throws IOException
	{
		
		System.out.println("-------------"+(System.getProperty("env")));
		
	//RestAssured code!
		UserCredentials userCredentials = new UserCredentials("iamfd", "password");
		
		given()
			.spec(Specutil.requestSpec(userCredentials))
		.when()
			.post("login")
		.then()
			.spec(Specutil.responseSpec_OK())
			.body("message",equalTo("Success"))
			.and()
			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-Schema/LoginResponseSchema.json"));
		
	}

}
