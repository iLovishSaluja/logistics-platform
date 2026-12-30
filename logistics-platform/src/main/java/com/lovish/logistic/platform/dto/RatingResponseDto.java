
package com.lovish.logistic.platform.dto;

import java.time.Instant;

public record RatingResponseDto(

		String id, String shipmentId, String customerId, Integer stars, String feedback, Instant createdAt

) {
}
