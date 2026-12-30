
package com.lovish.logistic.platform.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.lovish.logistic.platform.dto.DailyTrendDto;
import com.lovish.logistic.platform.dto.DateWiseTrendsDto;
import com.lovish.logistic.platform.entity.OnlinePayment;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.enums.CodCollectionStatus;
import com.lovish.logistic.platform.enums.PaymentStatus;
import com.lovish.logistic.platform.enums.RefundStatus;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.repository.OnlinePaymentRepository;
import com.lovish.logistic.platform.repository.ShipmentRepository;

@Service
public class DateWiseTrendsServiceImpl implements DateWiseTrendsService {

	private final ShipmentRepository shipmentRepository;
	private final OnlinePaymentRepository onlinePaymentRepository;

	private static final int MAX_DATE_RANGE_DAYS = 366;

	public DateWiseTrendsServiceImpl(ShipmentRepository shipmentRepository,
			OnlinePaymentRepository onlinePaymentRepository) {

		this.shipmentRepository = shipmentRepository;
		this.onlinePaymentRepository = onlinePaymentRepository;
	}

	@Override
	public DateWiseTrendsDto getDateWiseTrends(LocalDate startDate, LocalDate endDate) {

		// 1. Validate dates

		if (startDate == null || endDate == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Start date and end date are required");
		}

		if (endDate.isBefore(startDate)) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "End date cannot be before start date");
		}

		long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate) + 1;

		if (days > MAX_DATE_RANGE_DAYS) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date range cannot exceed 366 days");
		}

		// 2. Convert dates into an inclusive date range
		// End timestamp is exclusive.

		LocalDateTime startDateTime = startDate.atStartOfDay();

		LocalDateTime endDateTime = endDate.plusDays(1).atStartOfDay();

		// 3. Fetch records

		List<Shipment> shipments = shipmentRepository.findByCreatedAtBetween(startDateTime, endDateTime);

		List<OnlinePayment> payments = onlinePaymentRepository.findByCreatedAtBetweenAndStatusIn(startDateTime,
				endDateTime, List.of(PaymentStatus.PAID, PaymentStatus.REFUNDED));

		List<Shipment> codCollections = shipmentRepository.findByCodCollectedAtBetweenAndStatus(startDateTime,
				endDateTime, CodCollectionStatus.COLLECTED);

		// 4. Initialize every date with zero values.

		Map<LocalDate, DailyAccumulator> dailyData = new TreeMap<>();

		for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {

			dailyData.put(date, new DailyAccumulator());
		}

		// 5. Process shipments

		for (Shipment shipment : shipments) {

			if (shipment.getCreatedAt() == null) {
				continue;
			}

			LocalDate date = shipment.getCreatedAt().toLocalDate();

			DailyAccumulator accumulator = dailyData.get(date);

			if (accumulator == null) {
				continue;
			}

			accumulator.shipmentsCreated++;

			if (shipment.getStatus() != null) {

				String status = shipment.getStatus().name();

				accumulator.currentStatusDistribution.merge(status, 1L, Long::sum);
			}
		}

		// 6. Process successful online payments and refunds

		for (OnlinePayment payment : payments) {

			if (payment.getCreatedAt() == null) {
				continue;
			}

			LocalDate date = payment.getCreatedAt().toLocalDate();

			DailyAccumulator accumulator = dailyData.get(date);

			if (accumulator == null) {
				continue;
			}

			accumulator.successfulOnlinePayments++;

			if (payment.getAmount() != null) {

				accumulator.grossOnlineRevenue = accumulator.grossOnlineRevenue.add(payment.getAmount());
			}

			RefundStatus refundStatus = payment.getRefundStatus();

			boolean refundCompleted = refundStatus == RefundStatus.PROCESSED
					|| refundStatus == RefundStatus.PARTIALLY_REFUNDED;

			if (refundCompleted && payment.getRefundedAmount() != null) {

				accumulator.refundedAmount = accumulator.refundedAmount.add(payment.getRefundedAmount());
			}
		}

		// 7. Process COD collections

		for (Shipment shipment : codCollections) {

			if (shipment.getCodCollectedAt() == null) {
				continue;
			}

			LocalDate date = shipment.getCodCollectedAt().toLocalDate();

			DailyAccumulator accumulator = dailyData.get(date);

			if (accumulator == null) {
				continue;
			}

			accumulator.codCollections++;

			if (shipment.getCodCollectedAmount() != null) {

				accumulator.codCollectedAmount = accumulator.codCollectedAmount.add(shipment.getCodCollectedAmount());
			}
		}

		// 8. Build daily response and calculate period totals.

		List<DailyTrendDto> dailyTrends = new ArrayList<>();

		long totalShipments = 0;
		long totalPayments = 0;
		long totalCodCollections = 0;

		BigDecimal totalGrossRevenue = BigDecimal.ZERO;
		BigDecimal totalRefunded = BigDecimal.ZERO;
		BigDecimal totalCodAmount = BigDecimal.ZERO;

		for (Map.Entry<LocalDate, DailyAccumulator> entry : dailyData.entrySet()) {

			LocalDate date = entry.getKey();

			DailyAccumulator data = entry.getValue();

			BigDecimal netRevenue = data.grossOnlineRevenue.subtract(data.refundedAmount);

			totalShipments += data.shipmentsCreated;
			totalPayments += data.successfulOnlinePayments;
			totalCodCollections += data.codCollections;

			totalGrossRevenue = totalGrossRevenue.add(data.grossOnlineRevenue);

			totalRefunded = totalRefunded.add(data.refundedAmount);

			totalCodAmount = totalCodAmount.add(data.codCollectedAmount);

			// Include all possible shipment statuses with zero counts.

			Map<String, Long> statusDistribution = new LinkedHashMap<>();

			for (ShipmentStatus status : ShipmentStatus.values()) {

				statusDistribution.put(status.name(), data.currentStatusDistribution.getOrDefault(status.name(), 0L));
			}

			dailyTrends.add(new DailyTrendDto(date, data.shipmentsCreated, statusDistribution,
					data.successfulOnlinePayments, normalize(data.grossOnlineRevenue), normalize(data.refundedAmount),
					normalize(netRevenue), data.codCollections, normalize(data.codCollectedAmount)));
		}

		totalGrossRevenue = normalize(totalGrossRevenue);
		totalRefunded = normalize(totalRefunded);
		totalCodAmount = normalize(totalCodAmount);

		BigDecimal totalNetRevenue = normalize(totalGrossRevenue.subtract(totalRefunded));

		return new DateWiseTrendsDto(startDate, endDate, totalShipments, totalPayments, totalGrossRevenue,
				totalRefunded, totalNetRevenue, totalCodCollections, totalCodAmount, dailyTrends);
	}

	private BigDecimal normalize(BigDecimal amount) {

		return amount.setScale(2, RoundingMode.HALF_UP);
	}

	// Internal daily calculation holder.

	private static class DailyAccumulator {

		private long shipmentsCreated;

		private final Map<String, Long> currentStatusDistribution = new LinkedHashMap<>();

		private long successfulOnlinePayments;

		private BigDecimal grossOnlineRevenue = BigDecimal.ZERO;

		private BigDecimal refundedAmount = BigDecimal.ZERO;

		private long codCollections;

		private BigDecimal codCollectedAmount = BigDecimal.ZERO;
	}
}