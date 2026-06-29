package com.testcases;

import org.testng.annotations.Test;

import com.tests.api.BookingRequestService;

import demopayloadPOJO_onboarding.OnboardingRequest;
import demopayloadPOJO_prototype.OnboardingPrototype;
import io.restassured.response.Response;

public class DemoComplexPayloadTCs {
	
	@Test
	public void testComplexPayload() {
		OnboardingRequest request =
		        OnboardingPrototype.defaultRequest();
		
		
		System.out.println(request);

	
	}

}
