package demopayloadPOJO_prototype;

import java.util.List;

import demopayloadPOJO_common.SystemProperties;
import demopayloadPOJO_enum.ActionCode;
import demopayloadPOJO_onboarding.ContractPayload;
import demopayloadPOJO_onboarding.OnboardingRequest;

public class OnboardingPrototype {
	
	  public static OnboardingRequest defaultRequest() {

		  
		  ContractPayload contractPayload = ContractPayload.builder()
				                             .systemProperties(SystemProperties.builder().actionCode(ActionCode.ADD).build())
				                             .investorInfo(InvestorPrototype.defaultInvestor())
				                             .build();
		  
		  return OnboardingRequest.builder()
				     .dealerCode("3119")
	                 .repCode("SJ296")
                     .payload(List.of(contractPayload))
 	                .build();
	    }
		  
		  
	  

}
