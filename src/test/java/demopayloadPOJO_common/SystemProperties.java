package demopayloadPOJO_common;

import java.util.List;

import demopayloadPOJO_enum.ActionCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor

public class SystemProperties {

	private ActionCode actionCode;
	private OverwriteKeys overwriteKeys;
	private String concurrencyTimeStamp;
	private List<OriginalKeys> originalKeys;
	


}
