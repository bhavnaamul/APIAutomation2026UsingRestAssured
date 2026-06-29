package com.models.api.response;

import com.models.api.requests.BookingDates;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public class GETResponse {

	    private String firstname;
	    private String lastname;
	    private int totalprice;
	    private boolean depositpaid;
	    private BookingDates bookingdates;
	    private String additionalneeds;
	}
