package demopayloadPOJO;

import demopayloadPOJO_common.SystemProperties;
import demopayloadPOJO_enum.ActionCode;
import demopayloadPOJO_enum.YesNo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class ContactMethod {

    private SystemProperties systemProperties;

    private ContactType contactMethod;

    private String contact;

    private YesNo contactMethodInvalidFlag;

    private ActionCode actionCode;

    private Boolean contactMethodDisable;

    private Integer modifyModeContactSeqNo;
}