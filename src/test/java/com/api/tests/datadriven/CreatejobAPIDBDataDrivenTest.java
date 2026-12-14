package com.api.tests.datadriven;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.request.model.CreateJobPayload;
import com.utils.Specutil;

import io.restassured.module.jsv.JsonSchemaValidator;

public class CreatejobAPIDBDataDrivenTest {
	
	
	
	
	
	@Test(description="verify the Create job API response is shown correctly",groups= {"api","smoke","regression"},
			dataProviderClass = com.dataProvider.DataProviderUtil.class,
			dataProvider = "CreateJobAPIDBDataProvider")
	public void CreateJobAPITest(CreateJobPayload createJobPayload)
	{
		
		
		given()
		.spec(Specutil.requestSpecWithAuth(Role.FD, createJobPayload))
		.body(createJobPayload)
		.log().all()
		.when()
		.post("/job/create")
		.then()
		.spec(Specutil.responseSpec_OK())
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-Schema/CreateJobAPIResponseSchema.json"))
		.body("message",equalTo("Job created successfully. "))
		.body("data.mst_service_location_id", equalTo(1))
		.body("data",notNullValue());
		
	}
	
	

}
