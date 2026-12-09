package com.api.tests;

import static com.api.constant.Role.*;
import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.testng.annotations.Test;

import com.utils.Specutil;

import io.restassured.module.jsv.JsonSchemaValidator;

public class UserDetailsAPITest {
	
	@Test
	public void userDetailsAPITest() throws IOException
	{	
		given()
		.spec(Specutil.requestSpecWithAuth(FD))
		.when()
		.get("userdetails")
		.then()
		.spec(Specutil.responseSpec_OK())
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-Schema/UserDetailsResponseSchema.json"));
		
	}
	
	
	

}
