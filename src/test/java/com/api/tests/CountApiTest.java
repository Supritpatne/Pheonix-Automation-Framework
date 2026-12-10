package com.api.tests;

import static com.api.constant.Role.FD;
import static com.utils.AuthTokenProvider.getToken;
import static com.utils.ConfigManager.getProerty;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import static org.hamcrest.Matchers.*;


import org.testng.annotations.Test;

import com.utils.Specutil;

public class CountApiTest {

	@Test(description="verify the Count API response is shown correctly",groups= {"api","smoke","regression"})
	public void verifyCountAPIResponse()
	{
		
		given()
		.spec(Specutil.requestSpecWithAuth(FD))
		.when()
		.get("/dashboard/count")
		.then()
		.spec(Specutil.responseSpec_OK())
		.body("message", equalTo("Success"))
		.body("data", notNullValue())
		.body("data.size()", equalTo(3))
		.body("data.count", everyItem(greaterThanOrEqualTo(0)))
		.body("data.label", everyItem(not(blankOrNullString())))
		.body("data.key", containsInAnyOrder("pending_for_delivery","created_today","pending_fst_assignment"))
		.body(matchesJsonSchemaInClasspath("response-Schema/CountAPIResonseSchema-FD.json"));
		
	}
	
	@Test(description="verify the count API response for invalid toke  shown correct status code",groups= {"negative","smoke","regression"})
	public void countAPITest_MissingAuthToken()
	{
		
		given()
		.spec(Specutil.requestSpec())
		.when()
		.get("/dashboard/count")
		.then()
		.spec(Specutil.responseSpec_TEXT(401));
		
	}
	
	
	
	
}
