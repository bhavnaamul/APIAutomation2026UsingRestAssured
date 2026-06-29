package demopayloadPOJO;

import demopayloadPOJO_common.SystemProperties;
import demopayloadPOJO_enum.LanguageCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class InvestorInfo {

    private SystemProperties systemProperties;

    private Long partyId;

    private LanguageCode languageCode;

    private IndividualPerson individualPerson;

    private InvestorDetails investorDtl;
}