package demopayloadPOJO_common;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class ContactMethod {
	 private SystemProperties systemProperties;

	    private String contactMethod;

	    private String contact;

	    private String contactMethodInvalidFlag;

	    private String actionCode;

	    private Boolean contactMethodDisable;

	    private Integer modifyModeContactSeqNo;
	
}
