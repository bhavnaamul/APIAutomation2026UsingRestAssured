package com.base.api;

import com.models.api.requests.BookRequest;

public class BookingFactory {
	private BookingFactory() {
	}

	public static BookRequest createDefaultBooking() {

		return new BookRequest(BookingPrototype.defaultBooking());
	}
//
//	public static BookRequest premiumBooking() {
//
//		return new BookRequest(BookingPrototype.premiumBooking());
//	}

	public static BookRequest bookingWithoutFirstname() {

		return BookingPrototype.defaultBooking()

				.toBuilder()

				.firstname(null)

				.build();

	}

	public static BookRequest bookingWithoutLastname() {

		return BookingPrototype.defaultBooking()

				.toBuilder()

				.lastname(null)

				.build();

	}

	public static BookRequest bookingWithInvalidPrice() {

		return BookingPrototype.defaultBooking()

				.toBuilder()

				.totalprice(-100)

				.build();

	}

	public static BookRequest bookingWithDepositFalse() {

		return BookingPrototype.defaultBooking()

				.toBuilder()

				.depositpaid(false)

				.build();

	}

}
