package com.utils;

import static io.restassured.RestAssured.given;

import com.api.constant.Role;
import com.api.testscom.api.pojo.UserCredentials;

import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.*;


public class AuthTokenProvider {

	public static String getToken(Role role) {

		UserCredentials userCredentials = null;

		if (role == Role.FD) {
			userCredentials = new UserCredentials("iamfd", "password");
		} else if (role == Role.SUP) {
			userCredentials = new UserCredentials("iamsup", "password");
		} else if (role == Role.ENG) {
			userCredentials = new UserCredentials("iameng", "password");
		} else if (role == Role.QC) {
			userCredentials = new UserCredentials("iamqc", "password");
		}

		String token = given().baseUri(ConfigManager.getProerty("BASE_URI")).contentType(ContentType.JSON)
				.body(userCredentials).when().post("login").then().log().ifValidationFails().statusCode(200)
				.body("message", equalTo("Success")).extract().body().jsonPath().getString("data.token");

		return token;

	}

}
