package demopayloadPOJO;

import java.util.List;

import demopayloadPOJO_common.Address;
import demopayloadPOJO_enum.Gender;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class IndividualPerson {

    private PersonName personName;

    private String legalName;

    private String legalName2;

    private Integer dob;

    private List<Address> postalAddress;

    private String deathDate;

    private Gender gender;
}
