package com.api.tests;

import static com.utils.DateTimeUtil.getTimeWithDaysAgo;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.constant.Model;
import com.api.constant.OEM;
import com.api.constant.Platform;
import com.api.constant.Problem;
import com.api.constant.Product;
import com.api.constant.Role;
import com.api.constant.ServiceLocation;
import com.api.constant.Waranty_Status;
import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.request.model.CustomerAddress;
import com.api.request.model.CustomerProduct;
import com.api.request.model.Problems;
import com.utils.Specutil;

import io.restassured.module.jsv.JsonSchemaValidator;

public class CreatejobAPITest {
	
	CreateJobPayload createJobPayload;
	@BeforeMethod(description="Create payload")
	public void setUp()
	{
		Customer customer = new Customer("Ajay", "Bale", "9989876789", "", "ajay12@gmail.com", "");
		CustomerAddress customerAddress = new CustomerAddress("D-409", "Ajaz", "Rv","Nagar", "Banasha", "998767", "India", "KA");
		CustomerProduct customerProduct = new CustomerProduct(getTimeWithDaysAgo(10), "19026214325026", "99110987669118", "35051034261604", getTimeWithDaysAgo(10), Product.NEXUS_2.getCode(),
				Model.NEXUS_2_BLUE.getCode());
		
		Problems problems = new Problems(Problem.OVERHEATING.getCode(), "Battery Issue");
		List<Problems> problemList = new ArrayList<Problems>();
		problemList.add(problems);
		
		 createJobPayload = new CreateJobPayload(ServiceLocation.SERVICE_LOCATION_A.getCode(), Platform.FRONT_DESK.getCode(), Waranty_Status.IN_WARANTY.getCode(), OEM.GOODLE.getCode(), customer, customerAddress, customerProduct, problemList);
		
	}
	
	
	
	@Test(description="verify the Create job API response is shown correctly",groups= {"api","smoke","regression"})
	public void CreateJobAPITest()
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
