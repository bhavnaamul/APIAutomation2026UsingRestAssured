package com.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.context.ContextKeys;
import com.context.TestContext;
import com.context.TestContextManager;
import com.models.api.requests.BookRequest;
import com.models.api.requests.BookingDates;
import com.models.api.response.BookingResponse;
import com.models.api.response.CreateBookingResponse;
import com.tests.api.BookingRequestService;

import io.restassured.response.Response;

public class BookingCreationE2EValidation {

	private TestContext context = new TestContext();

//

	@Test
	public void createBookingTest1() {

		// BookRequest bookRequest = new BookRequest("Jim", "Brown", 111, true, new
		// BookingDates("2018-01-01", "2019-01-01"), "Breakfast");
		// builder pattern
		BookingDates bookingDates = BookingDates.builder().checkin("2018-01-01").checkout("2019-01-01").build();

		BookRequest bookRequest = BookRequest.builder().firstname("Jimmy").lastname("fallon").totalprice(111)
				.depositpaid(true).bookingdates(bookingDates).additionalneeds("Breakfast").build();

		BookingRequestService bookingRequestService = new BookingRequestService();
		Response bookReq = bookingRequestService.createBooking(bookRequest);
		System.out.println(bookReq.asPrettyString());

		CreateBookingResponse bookingResponse = bookReq.as(CreateBookingResponse.class); // Jackson gets invoked
																							// internally.

		// System.out.println(bookingResponse.getBooking().getFirstname());
		System.out.println("Booking ID for current request--->" + bookingResponse.getBookingid());

		Assert.assertEquals(bookingResponse.getBooking().getFirstname(), "Jimmy");

		// context.set(ContextKeys.BOOKING_ID, bookingResponse.getBookingid());

	  TestContextManager.getContext().set(ContextKeys.BOOKING_ID, bookingResponse.getBookingid());
	}

	@Test
	public void getBookingTest() {

		Integer bookingId = (Integer) TestContextManager.getContext().get(ContextKeys.BOOKING_ID);
		System.out.println("Booking ID from context--->" + bookingId);
		BookingRequestService bookingRequestService = new BookingRequestService();
		Response response = bookingRequestService.getBookingID(bookingId);

		BookingResponse bookingResponse = response.as(BookingResponse.class);
   
	}
//	@Test(enabled = false)
//	public void createBookingTest() {
//
//		BookingRequestService bookingRequestService = new BookingRequestService();
//		Response bookReq = bookingRequestService.createBooking("{\r\n" + "    \"firstname\" : \"Jim\",\r\n"
//				+ "    \"lastname\" : \"Brown\",\r\n" + "    \"totalprice\" : 111,\r\n"
//				+ "    \"depositpaid\" : true,\r\n" + "    \"bookingdates\" : {\r\n"
//				+ "        \"checkin\" : \"2018-01-01\",\r\n" + "        \"checkout\" : \"2019-01-01\"\r\n"
//				+ "    },\r\n" + "    \"additionalneeds\" : \"Breakfast\"\r\n" + "}");
//
//		System.out.println(bookReq.asPrettyString());
//
//	}
}
