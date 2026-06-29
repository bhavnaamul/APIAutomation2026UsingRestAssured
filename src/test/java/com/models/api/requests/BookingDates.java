package com.models.api.requests;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)

public class BookingDates {
	private String checkin;
	private String checkout;
	
//deep copy constructor
	public BookingDates(BookingDates other) {
		this.checkin = other.checkin;
		this.checkout = other.checkout;
	}
	
	

}
