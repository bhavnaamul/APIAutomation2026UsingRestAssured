package com.base.api;

import io.restassured.response.Response;

public class UserService {
	private RestClient restClient;

	public UserService() {

		restClient = new RestClient();
	}

	public Response createUser(Object request) {

		return restClient.post("/api/users", request);
	}

	public Response getUser(int userId) {

		return restClient.get("/api/users/" + userId);
	}
	
	/*
	 * 
	 *    public Response createBooking(Booking booking) {

        return post(Endpoints.CREATE_BOOKING, booking);
    }

    public Response getBooking(int bookingId) {

        return get(Endpoints.BOOKING + "/" + bookingId);
    }

    public Response updateBooking(int bookingId, Booking booking) {

        return put(Endpoints.BOOKING + "/" + bookingId, booking);
    }

    public Response deleteBooking(int bookingId) {

        return delete(Endpoints.BOOKING + "/" + bookingId);
    }
	 */
}