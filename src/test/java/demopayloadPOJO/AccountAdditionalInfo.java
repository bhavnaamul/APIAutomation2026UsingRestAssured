package demopayloadPOJO;

import java.util.List;

import demopayloadPOJO_common.ContactMethod;
import demopayloadPOJO_enum.YesNo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor

public class AccountAdditionalInfo {

    private YesNo policyOwnerGatekeeperFlag;

    private List<ContactMethod> annuitantContactMethod;

    private YesNo jointOwnerGatekeeperFlag;

    private YesNo jointAddressSameFlag;

    private String policyOwnerPercenatge;

    private String jointOwnerPercenatge;
}




