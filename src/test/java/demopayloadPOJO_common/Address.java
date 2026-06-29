package demopayloadPOJO_common;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class Address {

    private String streetNo;

    private String streetName;

    private String city;

    private String provinceCode;

    private String countryCode;

    private String postalCode;
}
