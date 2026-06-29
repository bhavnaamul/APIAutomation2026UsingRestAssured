package com.testcases;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import com.base.api.BookingFactory;
import com.models.api.requests.BookRequest;
import com.models.api.response.BookingResponse;

public class SanityTests {

	// BookingClient bookingClient = new BookingClient();

	@Test

	void createBooking() {

		BookRequest request = BookingFactory.createDefaultBooking();

//		BookingResponse response =	bookingClient.createBooking(request).as(BookingResponse.class);
//
//		assertEquals("Ajay",response.getBooking().getFirstname());

	}

}
