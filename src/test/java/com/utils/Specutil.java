package com.utils;

import static com.utils.ConfigManager.getProerty;

import org.hamcrest.Matchers;

import com.api.constant.Role;
import com.api.testscom.api.pojo.UserCredentials;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;


public class Specutil {
	
	//static methods
	
	//GET DELETE
	public static RequestSpecification requestSpec()
	{
		//take care of common request methods
		
		RequestSpecification request = new RequestSpecBuilder()
		.setBaseUri(getProerty("BASE_URI"))
		.setContentType(ContentType.JSON)
		.setAccept(ContentType.JSON)
		.log(LogDetail.URI)
		.log(LogDetail.METHOD)
		.log(LogDetail.HEADERS)
		.log(LogDetail.BODY)
		.build();
		
		return request;
	}
	
	public static RequestSpecification requestSpec(Object userCred)
	{
		//take care of common request methods
		
		RequestSpecification request = new RequestSpecBuilder()
		.setBaseUri(getProerty("BASE_URI"))
		.setContentType(ContentType.JSON)
		.setAccept(ContentType.JSON)
		.setBody(userCred)
		.log(LogDetail.URI)
		.log(LogDetail.METHOD)
		.log(LogDetail.HEADERS)
		.log(LogDetail.BODY)
		.build();
		
		return request;
	}
	
	public static RequestSpecification requestSpecWithAuth(Role role)
	{
		RequestSpecification request = new RequestSpecBuilder()
				.setBaseUri(getProerty("BASE_URI"))
				.setContentType(ContentType.JSON)
				.setAccept(ContentType.JSON)
				.addHeader("Authorization", AuthTokenProvider.getToken(role))
				.log(LogDetail.URI)
				.log(LogDetail.METHOD)
				.log(LogDetail.HEADERS)
				.log(LogDetail.BODY)
				.build();
				
				return request;
	}
	
	public static RequestSpecification requestSpecWithAuth(Role role, Object payload)
	{
		RequestSpecification request = new RequestSpecBuilder()
				.setBaseUri(getProerty("BASE_URI"))
				.setContentType(ContentType.JSON)
				.setAccept(ContentType.JSON)
				.addHeader("Authorization", AuthTokenProvider.getToken(role))
				.setBody(payload)
				.log(LogDetail.URI)
				.log(LogDetail.METHOD)
				.log(LogDetail.HEADERS)
				.log(LogDetail.BODY)
				.build();
				
				return request;
	}
	
	
	
	public static ResponseSpecification responseSpec_OK()
	{
		ResponseSpecification response = new ResponseSpecBuilder()
		.expectContentType(ContentType.JSON)
		.expectStatusCode(200)
		.expectResponseTime(Matchers.lessThan(1000L))
		.log(LogDetail.ALL)
		.build();
		return response;
		
		
	}
	
	public static ResponseSpecification responseSpec_JSON(int statusCode)
	{
		ResponseSpecification response = new ResponseSpecBuilder()
		.expectContentType(ContentType.JSON)
		.expectStatusCode(statusCode)
		.expectResponseTime(Matchers.lessThan(1000L))
		.log(LogDetail.ALL)
		.build();
		return response;
		
		
	}
	
	public static ResponseSpecification responseSpec_TEXT(int statusCode)
	{
		ResponseSpecification response = new ResponseSpecBuilder()
		.expectStatusCode(statusCode)
		.expectResponseTime(Matchers.lessThan(1000L))
		.log(LogDetail.ALL)
		.build();
		return response;
		
		
	}
	

}
