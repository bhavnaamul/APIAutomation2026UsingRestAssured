package demopayloadPOJO;

import java.util.List;

import demopayloadPOJO_common.SystemProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    private SystemProperties systemProperties;

    private List<String> addressLine;

    private String streetName;

    private String streetNo;

    private String postalCode;

    private String city;

    private Province provinceCode;

    private Country countryCode;

    private String streetType;

    private Direction streetDirectionCode;

    private Integer recordType;
}