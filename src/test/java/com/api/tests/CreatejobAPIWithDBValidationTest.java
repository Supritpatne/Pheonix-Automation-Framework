package com.api.tests;

import static com.utils.DateTimeUtil.getTimeWithDaysAgo;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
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
import com.database.dao.CustomerAddressDao;
import com.database.dao.CustomerDao;
import com.database.dao.CustomerProductDao;
import com.database.dao.JobHeadDao;
import com.database.dao.MapJobProblemDao;
import com.database.model.CustomerAddressDBModel;
import com.database.model.CustomerDBModel;
import com.database.model.CustomerProductDBModel;
import com.database.model.JobHeadModel;
import com.database.model.MapJobProblemModel;
import com.utils.Specutil;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class CreatejobAPIWithDBValidationTest {
	
	private Customer customer;
	private CustomerAddress customerAddress;
	private CustomerProduct customerProduct;
	
	CreateJobPayload createJobPayload;
	@BeforeMethod(description="Create payload")
	public void setUp()
	{
		 customer = new Customer("Ajay", "Bale", "9989876789", "", "ajay12@gmail.com", "");
		 customerAddress = new CustomerAddress("D-409", "Ajaz", "Rv","Nagar", "Banasha", "998767", "India", "KA");
		 customerProduct = new CustomerProduct(getTimeWithDaysAgo(10), "19501614327040", "65911080169118", "35051034261604", getTimeWithDaysAgo(10), Product.NEXUS_2.getCode(),
				Model.NEXUS_2_BLUE.getCode());
		
		Problems problems = new Problems(Problem.OVERHEATING.getCode(), "Battery Issue");
		List<Problems> problemList = new ArrayList<Problems>();
		problemList.add(problems);
		
		 createJobPayload = new CreateJobPayload(ServiceLocation.SERVICE_LOCATION_A.getCode(), Platform.FRONT_DESK.getCode(), Waranty_Status.IN_WARANTY.getCode(), OEM.GOODLE.getCode(), customer, customerAddress, customerProduct, problemList);
		
	}
	
	
	
	@Test(description="verify the Create job API response is shown correctly",groups= {"api","smoke","regression"})
	public void CreateJobAPITest()
	{
		
		
     Response response = given()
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
		.body("data",notNullValue())
		.extract().response();
		//.extract().body().jsonPath().getInt("data.tr_customer_id");
     
		System.out.println("===========");
		
		int customerId = response.then().extract().body().jsonPath().getInt("data.tr_customer_id");
		System.out.println(customerId);
		
		
		CustomerDBModel customerDataFromDB = CustomerDao.getcustomerInfo(customerId);
		System.out.println(customerDataFromDB);
		
		Assert.assertEquals(customer.first_name(), customerDataFromDB.first_name());
		Assert.assertEquals(customer.last_name(), customerDataFromDB.last_name());
		Assert.assertEquals(customer.mobile_number(), customerDataFromDB.mobile_number());
		Assert.assertEquals(customer.email_id(), customerDataFromDB.email_id());
		Assert.assertEquals(customer.email_id_alt(), customerDataFromDB.email_id_alt());
		Assert.assertEquals(customer.mobile_number_alt(), customerDataFromDB.mobile_number_alt());
		System.out.println("===========");
		
		int tr_job_head_id = response.then().extract().body().jsonPath().getInt("data.id");
		
		MapJobProblemModel jobDataFromDB = MapJobProblemDao.getProblemDetails(tr_job_head_id);
		Assert.assertEquals(jobDataFromDB.mst_problem_id(), createJobPayload.problems().get(0).id());
		Assert.assertEquals(jobDataFromDB.mst_problem_id(), createJobPayload.problems().get(0).remark());
		
		System.out.println("===========");
		
		System.out.println(customerDataFromDB.tr_customer_address_id());
		CustomerAddressDBModel customerAddressFromDB = CustomerAddressDao.getCustomerAddress(customerDataFromDB.tr_customer_address_id());
		
		Assert.assertEquals(customerAddressFromDB.apartment_name(), customerAddress.apartment_name());
		Assert.assertEquals(customerAddressFromDB.area(), customerAddress.area());
		Assert.assertEquals(customerAddressFromDB.flat_number(), customerAddress.flat_number());
		Assert.assertEquals(customerAddressFromDB.country(), customerAddress.country());
		Assert.assertEquals(customerAddressFromDB.state(), customerAddress.state());
		Assert.assertEquals(customerAddressFromDB.landmark(), customerAddress.landmark());
		Assert.assertEquals(customerAddressFromDB.pincode(), customerAddress.pincode());
		Assert.assertEquals(customerAddressFromDB.landmark(), customerAddress.landmark());
		System.out.println("===========");
		
		int productId = response.then().extract().body().jsonPath().getInt("data.tr_customer_product_id");
		
		
		CustomerProductDBModel customerProductDBData = CustomerProductDao.getCustomerProduct(productId);
		
		Assert.assertEquals(customerProductDBData.mst_model_id(), customerProduct.mst_model_id());
		Assert.assertEquals(customerProductDBData.dop(), customerProduct.dop());
		Assert.assertEquals(customerProductDBData.imei1(), customerProduct.imei1());
		Assert.assertEquals(customerProductDBData.imei2(), customerProduct.imei2());
		Assert.assertEquals(customerProductDBData.popurl(), customerProduct.popurl());
		System.out.println("===========");
		
		JobHeadModel jobHeadFromJB = JobHeadDao.getDataFromJobHead(customerId);
		Assert.assertEquals(jobHeadFromJB.mst_service_location_id(), createJobPayload.mst_service_location_id());
		
		
		
		
		
	}
	
	

}
