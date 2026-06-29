package com.tests.api;

import com.base.api.BaseService;

import io.restassured.response.Response;

public class BookingRequestService extends BaseService {

	private static final String BASE_PATH = "/booking";

	public Response createBooking(Object payload) {
		return postrequest(payload, BASE_PATH);
	}

	public Response getBookingID(int bookingId) {
		return getrequest(BASE_PATH + "/" + bookingId);
	}

	

}
