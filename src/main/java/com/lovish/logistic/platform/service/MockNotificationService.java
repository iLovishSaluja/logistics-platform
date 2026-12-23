
package com.lovish.logistic.platform.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("!dev")
public class MockNotificationService implements DeliveryOtpNotificationService {

	private static final Logger logger = LoggerFactory.getLogger(MockNotificationService.class);

	@Override
	public void sendDeliveryOtp(String phoneNumber, String otp) {

		logger.info("DEV OTP notification requested for phone ending in {}",
				phoneNumber == null || phoneNumber.length() < 4 ? "****"
						: phoneNumber.substring(phoneNumber.length() - 4));

		// TEMPORARY: Remove immediately after local testing.
		logger.info("TEMP DEV TEST OTP: {}", otp);
	}
}