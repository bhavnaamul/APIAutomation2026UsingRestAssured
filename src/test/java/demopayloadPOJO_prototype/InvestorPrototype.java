package demopayloadPOJO_prototype;

import demopayloadPOJO.IndividualPerson;
import demopayloadPOJO.InvestorInfo;
import demopayloadPOJO.PersonName;
import demopayloadPOJO_enum.Gender;
import demopayloadPOJO_enum.LanguageCode;

public class InvestorPrototype {
	
	public static InvestorInfo defaultInvestor() {
		
		return InvestorInfo.builder()
				.partyId(0L)
				.languageCode(LanguageCode.E)
				.individualPerson(IndividualPerson.builder()
						  .personName(PersonName.builder()
						  .firstName("Bhavna")
						  .lastName("Doe")
						  .build())
				
				.gender(Gender.F)
				.build())
               .build();
		
	}

}
