
package com.lovish.logistic.platform.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DeliveryOtpNotificationServiceImpl implements DeliveryOtpNotificationService {

	private static final Logger logger = LoggerFactory.getLogger(DeliveryOtpNotificationServiceImpl.class);

	@Override
	public void sendDeliveryOtp(String phoneNumber, String otp) {
		String phoneSuffix = phoneNumber == null || phoneNumber.length() < 4 ? "****"
				: phoneNumber.substring(phoneNumber.length() - 4);

		logger.info("DEV OTP notification requested for phone ending in {}", phoneSuffix);

		// Never log the actual OTP.
		// This implementation does not send a real SMS.
	}
}
