
package com.lovish.logistic.platform.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record DateWiseTrendsDto(

        LocalDate startDate,

        LocalDate endDate,

        long totalShipmentsCreated,

        long totalSuccessfulOnlinePayments,

        BigDecimal totalGrossOnlineRevenue,

        BigDecimal totalRefundedAmount,

        BigDecimal totalNetOnlineRevenue,

        long totalCodCollections,

        BigDecimal totalCodCollectedAmount,

        List<DailyTrendDto> dailyTrends

) {
}