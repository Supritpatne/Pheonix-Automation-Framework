package com.api.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.joda.time.Instant;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.request.model.CustomerAddress;
import com.api.request.model.CustomerProduct;
import com.api.request.model.Problems;
import static com.utils.DateTimeUtil.*;
import com.utils.Specutil;

import io.restassured.module.jsv.JsonSchemaValidator;

public class CreatejobAPITest {
	
	
	
	@Test
	public void CreateJobAPITest()
	{
		
		Customer customer = new Customer("Ajay", "Bale", "9989876789", "", "ajay12@gmail.com", "");
		CustomerAddress customerAddress = new CustomerAddress("D-409", "Ajaz", "Rv","Nagar", "Banasha", "998767", "India", "KA");
		CustomerProduct customerProduct = new CustomerProduct(getTimeWithDaysAgo(10), "11016214325426", "15118987669118", "35359034261604", getTimeWithDaysAgo(10), 1, 1);
		Problems problems = new Problems(1, "Battery Issue");
		List<Problems> problemList = new ArrayList<Problems>();
		problemList.add(problems);
		
		CreateJobPayload createJobPayload = new CreateJobPayload(0, 2, 1, 1, customer, customerAddress, customerProduct, problemList);
		
		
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
