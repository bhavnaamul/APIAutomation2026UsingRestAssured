package com.models.api.requests;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)

public class BookRequest {

	private String firstname;
	private String lastname;
	private int totalprice;
	private boolean depositpaid;
	private BookingDates bookingdates;
	private String additionalneeds;

	// Deep Clone Constructor
	public BookRequest(BookRequest other) {

		this.firstname = other.firstname;
		this.lastname = other.lastname;
		this.totalprice = other.totalprice;
		this.depositpaid = other.depositpaid;
		this.additionalneeds = other.additionalneeds;

		this.bookingdates = other.bookingdates != null ? new BookingDates(other.bookingdates) : null;
	}
}

//	public BookRequest(String firstname, String lastname, int totalprice, boolean depositpaid,
//			BookingDates bookingdates, String additionalneeds) {
//		super();
//		this.firstname = firstname;
//		this.lastname = lastname;
//		this.totalprice = totalprice;
//		this.depositpaid = depositpaid;
//		this.bookingdates = bookingdates;
//		this.additionalneeds = additionalneeds;
//	}
