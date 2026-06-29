package enterprisepck;

import io.restassured.response.Response;

public class BookingService extends BaseClient {

	public Response createBooking(Booking booking) {

		return post("/booking", booking);

	}

	public Response getBooking(int bookingId) {

		return get("/booking/" + bookingId);

	}

}