package com.base.api;

import io.restassured.response.Response;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;


public class RestClient {
	  public Response get(String endpoint) {

	        return given()
	                .spec(RequestSpecFactory.getDefaultSpec())
	                .when()
	                .get(endpoint);
	    }

	    public Response post(
	            String endpoint,
	            Object payload) {

	        return given()
	                .spec(RequestSpecFactory.getDefaultSpec())
	                .body(payload)
	                .when()
	                .post(endpoint);
	    }

	    public Response put(
	            String endpoint,
	            Object payload) {

	        return given()
	                .spec(RequestSpecFactory.getDefaultSpec())
	                .body(payload)
	                .when()
	                .put(endpoint);
	    }

	    public Response delete(String endpoint) {

	        return given()
	                .spec(RequestSpecFactory.getDefaultSpec())
	                .when()
	                .delete(endpoint);
	    }


}
