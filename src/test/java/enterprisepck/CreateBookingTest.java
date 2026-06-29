package enterprisepck;

import org.testng.Assert;
import org.testng.annotations.Test;
import enterprisepck.Booking;
import enterprisepck.BookingDates;
import io.restassured.response.Response;

public class CreateBookingTest {

	@Test
	public void shouldCreateBooking() {

		// Request POJO
		Booking booking = new Booking("Jim", "Brown", 111, true, new BookingDates("2018-01-01", "2019-01-01"),
				"Breakfast");
		BookingService bookingService = new BookingService();
		System.out.println(bookingService.createBooking(booking).asPrettyString()); // serialize java to JSON
		Response response = bookingService.createBooking(booking);
		BookingResponse Bookingresponse = response.as(BookingResponse.class);

		// Assertions
		Assert.assertTrue(Bookingresponse.getBookingid() > 0);

		Assert.assertEquals(Bookingresponse.getBooking().getFirstname(), "Jim");

		Assert.assertEquals(Bookingresponse.getBooking().getLastname(), "Brown");

		Assert.assertEquals(Bookingresponse.getBooking().getTotalprice(), 111);

	}

	@Test
	public void shouldCreateBooking2() {

		// Request POJO
		//// Use Setter Methods (Good for Learning)
		BookingDates bookingDates = new BookingDates();
		bookingDates.setCheckin("2018-01-01");
		bookingDates.setCheckout("2019-01-01");

		Booking booking = new Booking();
		booking.setFirstname("Jim");
		booking.setLastname("Brown");
		booking.setTotalprice(111);
		booking.setDepositpaid(true);
		booking.setBookingdates(bookingDates);
		booking.setAdditionalneeds("Breakfast");

		BookingService bookingService = new BookingService();
		System.out.println(bookingService.createBooking(booking).asPrettyString()); // serialize java to JSON
		Response response = bookingService.createBooking(booking);
		BookingResponse Bookingresponse = response.as(BookingResponse.class);

		// Assertions
		Assert.assertTrue(Bookingresponse.getBookingid() > 0);

		Assert.assertEquals(Bookingresponse.getBooking().getFirstname(), "Jimmy");

		Assert.assertEquals(Bookingresponse.getBooking().getLastname(), "Parsom");

		Assert.assertEquals(Bookingresponse.getBooking().getTotalprice(), 111);

	}

	@Test
	public void shouldCreateBooking3() {

		// Request POJO

		/*
		 * Advantages Self-documenting. Easy to read. Safe when new fields are added.
		 * Widely used in enterprise Java projects.
		 */
		Booking booking = Booking.builder().firstname("Jim").lastname("Brown").totalprice(111).depositpaid(true)
				.bookingdates(BookingDates.builder().checkin("2018-01-01").checkout("2019-01-01").build())
				.additionalneeds("Breakfast").build();

		// Use Lombok Builder --> Most recommended way to create POJO objects
		BookingService bookingService = new BookingService();
		System.out.println(bookingService.createBooking(booking).asPrettyString()); // serialize java to JSON
		Response response = bookingService.createBooking(booking);
		BookingResponse Bookingresponse = response.as(BookingResponse.class);

		// Assertions
		Assert.assertTrue(Bookingresponse.getBookingid() > 0);

		Assert.assertEquals(Bookingresponse.getBooking().getFirstname(), "Taylor");

		Assert.assertEquals(Bookingresponse.getBooking().getLastname(), "Swift");

		Assert.assertEquals(Bookingresponse.getBooking().getTotalprice(), 111);

	}

}