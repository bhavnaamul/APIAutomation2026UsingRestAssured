package demopayloadPOJO_onboarding;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OnboardingRequest {
//root pojo
	private long onboardingReqId;
	private String dealerCode;
	private String repCode;
	private String userId;
	private String userName;
	private List<ContractPayload> payload;

}
