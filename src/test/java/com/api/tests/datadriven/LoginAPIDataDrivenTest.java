package com.api.tests.datadriven;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.services.AuthService;
import com.dataProvider.api.bean.UserBean;
import com.utils.Specutil;

public class LoginAPIDataDrivenTest {
	
//	private UserCredentials userCredentials;
//	@BeforeMethod(description="Create the payload for login API")
//	public void setUp()
//	{
//		 userCredentials = new UserCredentials("iamfd", "password");
//	}
//	
	
	private AuthService authService;
	
	@BeforeMethod(description = "Initializing the Auth Service")
	public void setup()
	{
		authService = new AuthService();
	}
	
	
	@Test(description="Verify if login api is working for user iamfd", 
			groups= {"api","regression","smoke,datadriven"},
			dataProviderClass = com.dataProvider.DataProviderUtil.class,
			dataProvider = "LoginAPIDataProvider")
	public  void loginAPITest(UserBean userbean) 
	{
		
		System.out.println("-------------"+(System.getProperty("env")));
		
	//RestAssured code!
		
		authService.login(userbean)
		.then()
			.spec(Specutil.responseSpec_OK())
			.body("message",equalTo("Success"))
			.and()
			.body(matchesJsonSchemaInClasspath("response-Schema/LoginResponseSchema.json"));
		
	}

}
