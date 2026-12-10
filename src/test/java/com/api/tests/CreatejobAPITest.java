package com.api.tests;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.pojo.CreateJobPayload;
import com.api.pojo.Customer;
import com.api.pojo.CustomerAddress;
import com.api.pojo.CustomerProduct;
import com.api.pojo.Problems;
import com.utils.AuthTokenProvider;
import com.utils.ConfigManager;
import com.utils.Specutil;

import io.restassured.http.ContentType;

public class CreatejobAPITest {
	
	
	
	@Test
	public void CreateJobAPITest()
	{
		
		Customer customer = new Customer("Ajay", "Bale", "9989876789", "", "ajay12@gmail.com", "");
		CustomerAddress customerAddress = new CustomerAddress("D-409", "Ajaz", "Rv","Nagar", "Banasha", "998767", "India", "KA");
		CustomerProduct customerProduct = new CustomerProduct("2026-07-13T18:30:00.000Z", "10026264335486", "35318987669168", "35359034261604", "2026-07-13T18:30:00.000Z", 1, 1);
		Problems problems = new Problems(1, "Battery Issue");
		Problems[] problemsArray = new Problems[1];
		problemsArray[0]=problems;
		
		CreateJobPayload createJobPayload = new CreateJobPayload(0, 2, 1, 1, customer, customerAddress, customerProduct, problemsArray);
		
		
		given()
		.spec(Specutil.requestSpecWithAuth(Role.FD, createJobPayload))
		.body(createJobPayload)
		.log().all()
		.when()
		.post("/job/create")
		.then()
		.spec(Specutil.responseSpec_OK());
		
	}
	
	

}
