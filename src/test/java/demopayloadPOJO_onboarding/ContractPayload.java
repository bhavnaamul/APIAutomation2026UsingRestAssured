package demopayloadPOJO_onboarding;

import java.util.List;


import demopayloadPOJO.AccountAdditionalInfo;
import demopayloadPOJO.AccountAnnuitantInfo;
import demopayloadPOJO.AccountInformation;
import demopayloadPOJO.BeneficiaryInfo;
import demopayloadPOJO.InvestorInfo;
import demopayloadPOJO.SpouseInfo;
import demopayloadPOJO.TenantInfo;
import demopayloadPOJO_common.SystemProperties;
import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class ContractPayload {
	
	    private SystemProperties systemProperties;

	    private AccountInformation accountInformation;

	    private Long contractReqId;

	    private AccountAdditionalInfo accountAdditionalInfo;

	    private InvestorInfo investorInfo;

	    private BeneficiaryInfo beneficiaryInfo;

	    private List<AccountAnnuitantInfo> accountAnnuitantInfos;

	    private TenantInfo tenantInfo;
	    
	    private List<SuccessorInfo> successorInfos;

	    private SpouseInfo spouseInfo;

}
