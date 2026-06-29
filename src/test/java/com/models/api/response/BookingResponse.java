package com.models.api.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.models.api.requests.BookingDates;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class BookingResponse {

    private String firstname;

    private String lastname;

    private int totalprice;

    private boolean depositpaid;

    private BookingDates bookingdates;

    private String additionalneeds;
}