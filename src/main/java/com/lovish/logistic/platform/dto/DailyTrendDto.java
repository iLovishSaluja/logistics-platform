
package com.lovish.logistic.platform.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public record DailyTrendDto(

		LocalDate date,

		long shipmentsCreated,

		Map<String, Long> currentShipmentStatusDistribution,

		long successfulOnlinePayments,

		BigDecimal grossOnlineRevenue,

		BigDecimal refundedAmount,

		BigDecimal netOnlineRevenue,

		long codCollections,

		BigDecimal codCollectedAmount

) {
}