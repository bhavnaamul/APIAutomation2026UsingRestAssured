package com.base.api;

import io.restassured.response.Response;

public class LoginService {
	private RestClient restClient;

	public LoginService() {

		restClient = new RestClient();
	}

	public Response login(Object request) {

		return restClient.post("/api/login", request);
	}
}