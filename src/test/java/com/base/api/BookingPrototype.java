package com.base.api;

import com.models.api.requests.BookRequest;
import com.models.api.requests.BookingDates;

public class BookingPrototype {

//	private BookingPrototype() {
//		// private constructor to prevent instantiation
//	}

//	public static BookRequest defaultBooking() {
//		// BookRequest bookingOrder = new BookRequest();
//
//		return BookRequest.builder().firstname("Ajay").lastname("Nilakantan").totalprice(500).depositpaid(true)
//				.bookingdates(BookingDates.builder().checkin("2026-01-01").checkout("2026-01-10").build())
//				.additionalneeds("Breakfast").build();

	private BookingPrototype() {
	}

	public static BookRequest defaultBooking() {

		return BookRequest.builder()

				.firstname("Ajay")

				.lastname("Nilakantan")

				.totalprice(500)

				.depositpaid(true)

				.bookingdates(

						BookingDates.builder()

								.checkin("2026-01-01")

								.checkout("2026-01-10")

								.build())

				.additionalneeds("Breakfast")

				.build();

	}

//	public static BookRequest cashBooking() {
//
//		return BookingFactory.createDefaultBooking().toBuilder().depositpaid(false).build();
//	}
//
//	public static BookRequest premiumBooking() {
//
//		return BookingFactory.createDefaultBooking().toBuilder().totalprice(5000)
//				.additionalneeds("Breakfast,Lunch,Dinner").build();
//	}

}
