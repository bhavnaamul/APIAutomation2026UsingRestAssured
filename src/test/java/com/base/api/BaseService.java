package com.base.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
public class BaseService {
	
	private static final String BASE_URL = "https://restful-booker.herokuapp.com/";
	private RequestSpecification requestSpecification;
	
	public BaseService() {
		requestSpecification = RestAssured.given().baseUri(BASE_URL);
	}
	
	protected Response postrequest(Object payload, String endpoint) {
		return requestSpecification
			.contentType("application/json")
			.body(payload)
			.post(endpoint);
	}
	
	protected Response getrequest(String endpoint) {
		//endpoint=https://restful-booker.herokuapp.com/booking/:id

		return requestSpecification.header("Accept","application/json").get(endpoint);
	}
}
