package com.base.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecFactory {
	 private RequestSpecFactory() {}

	    public static RequestSpecification getDefaultSpec() {

	        return new RequestSpecBuilder()
	                .setBaseUri(ConfigManager.getBaseUrl())
	                .setContentType(ContentType.JSON)
	                .build();
	    }
	
}
