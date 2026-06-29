package com.testcases;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import com.base.api.BookingFactory;
import com.context.TestContext;
import com.models.api.requests.BookRequest;
import com.models.api.requests.BookingDates;
import com.models.api.response.BookingResponse;
import com.tests.api.BookingRequestService;

import io.restassured.response.Response;

public class PrototypeTestcases {

	private TestContext context = new TestContext();
	String value50 =
	        "A".repeat(50);

	String value51 =
	        "A".repeat(51);
	
	String value100 =
	        "Bhavna".repeat(100);
//

	@Test(enabled = false)
	public void createDefaultBookingOrder() {

		BookRequest booking = BookingFactory.createDefaultBooking();

		BookingRequestService bookingRequestService = new BookingRequestService();
		Response bookReq = bookingRequestService.createBooking(booking);
		System.out.println(bookReq.asPrettyString());

		BookingResponse bookingResponse = bookReq.as(BookingResponse.class); // Jackson gets invoked
		// Assert.assertEquals(bookingResponse.getBooking().getFirstname(), "John");
		// internally.

	}

	@Test(enabled = false)
	public void onlyFirstNameUpdate() {

		BookRequest booking = BookingFactory.createDefaultBooking().toBuilder().firstname("Jane").build();
		BookingRequestService bookingRequestService = new BookingRequestService();
		Response bookReq = bookingRequestService.createBooking(booking);
		System.out.println(bookReq.asPrettyString());
		assertEquals("Jane", booking.getFirstname());
	}

	@Test(enabled = false)
	public void depositeUpdate() {

		BookRequest booking = BookingFactory.createDefaultBooking().toBuilder().depositpaid(false).build();
		BookingRequestService bookingRequestService = new BookingRequestService();
		Response bookReq = bookingRequestService.createBooking(booking);
		System.out.println(bookReq.asPrettyString());

		
	}

	@Test(enabled = false)
	public void nestedObjectUpdates() {

		BookRequest booking = BookingFactory.createDefaultBooking().toBuilder()
				.bookingdates(BookingDates.builder().checkin("2024-01-01").build()).build();
		BookingRequestService bookingRequestService = new BookingRequestService();
		Response bookReq = bookingRequestService.createBooking(booking);
		System.out.println(bookReq.asPrettyString());
	}

//	@Test(enabled = false)
//	public void bookingVariantTC() {
//
//		BookRequest booking = BookingFactory.premiumBooking();
//		BookingRequestService bookingRequestService = new BookingRequestService();
//		Response bookReq = bookingRequestService.createBooking(booking);
//		System.out.println(bookReq.asPrettyString());
//	}
	
	@Test(enabled = false)
	public void invaliddates() {

		BookingDates invalidDates =
		        BookingDates.builder()
		                .checkin("abcd")
		                .checkout("xyz")
		                .build();
		
		BookRequest request =
		        BookingFactory.createDefaultBooking()
		                .toBuilder()
		                .bookingdates(invalidDates)
		                .build();
		
		BookingRequestService bookingRequestService = new BookingRequestService();
		Response bookReq = bookingRequestService.createBooking(request);
		System.out.println(bookReq.asPrettyString());
	
	}
	
	@Test(enabled = false)
	public void boundaryTestForFirstName() {
		
		BookRequest request =
		        BookingFactory.createDefaultBooking()
		                .toBuilder()
		                .firstname(value50)
		                .build();
		BookingRequestService bookingRequestService = new BookingRequestService();
		Response bookReq = bookingRequestService.createBooking(request);
		System.out.println(bookReq.asPrettyString());
	
		
	}
	
	@Test(enabled = true)
	public void boundaryTestForFirstNameInput() {
		
		BookRequest request =
		        BookingFactory.createDefaultBooking()
		                .toBuilder()
		                .firstname(value100)
		                .build();
		BookingRequestService bookingRequestService = new BookingRequestService();
		Response bookReq = bookingRequestService.createBooking(request);
		System.out.println(bookReq.asPrettyString());
	
		
	}

}
