package enterprisepck;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {
//This class represents the entire response.
    private int bookingid;

    private Booking booking;

}
