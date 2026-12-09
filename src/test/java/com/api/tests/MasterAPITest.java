package com.api.tests;

import static com.api.constant.Role.FD;
import static com.utils.AuthTokenProvider.getToken;
import static com.utils.ConfigManager.getProerty;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.utils.AuthTokenProvider;
import com.utils.ConfigManager;
import com.utils.Specutil;

import io.restassured.module.jsv.JsonSchemaValidator;

public class MasterAPITest {
	
	@Test
	public void masterAPITest()
	{
		given()
		.spec(Specutil.requestSpecWithAuth(FD))
		.when()
		.post("master") // default content-Tpe application/url-formencoded
		.then()
		.spec(Specutil.responseSpec_OK())
		.body("message", equalTo("Success"))
		.body("data", notNullValue())
		.body("data", hasKey("mst_model"))
		.body("data", hasKey("mst_oem"))
		.body("$", hasKey("data"))
		.body("$", hasKey("message"))
		.body("data.mst_oem.size()", greaterThan(0))
		.body("data.mst_model.size()", greaterThan(0))
		.body("data.mst_oem.id", everyItem(notNullValue()))
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-Schema/MasterAPIResponseSchems.json"));
		

	}
	
	
	@Test
	public void invalidMasterAPITest()
	{
		
		given()
		.spec(Specutil.requestSpec())
		.when()
		.post("master")
		.then()
		.spec(Specutil.responseSpec_TEXT(401));
		
		
	}
	
	
	

}
