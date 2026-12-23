
package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import com.lovish.logistic.platform.dto.DateWiseTrendsDto;
import com.lovish.logistic.platform.entity.OnlinePayment;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.enums.CodCollectionStatus;
import com.lovish.logistic.platform.enums.PaymentStatus;
import com.lovish.logistic.platform.enums.RefundStatus;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.repository.OnlinePaymentRepository;
import com.lovish.logistic.platform.repository.ShipmentRepository;

@ExtendWith(MockitoExtension.class)
class DateWiseTrendsServiceImplTest {

	@Mock
	private ShipmentRepository shipmentRepository;

	@Mock
	private OnlinePaymentRepository onlinePaymentRepository;

	@InjectMocks
	private DateWiseTrendsServiceImpl trendsService;

	private Shipment createShipment(LocalDateTime createdAt, ShipmentStatus status) {

		Shipment shipment = new Shipment();
		shipment.setCreatedAt(createdAt);
		shipment.setStatus(status);

		return shipment;
	}

	private OnlinePayment createPayment(LocalDateTime createdAt, String amount, String refundedAmount,
			RefundStatus refundStatus) {

		OnlinePayment payment = new OnlinePayment();

		payment.setCreatedAt(createdAt);
		payment.setStatus(PaymentStatus.PAID);
		payment.setAmount(new BigDecimal(amount));
		payment.setRefundedAmount(new BigDecimal(refundedAmount));
		payment.setRefundStatus(refundStatus);

		return payment;
	}

	private Shipment createCodCollection(LocalDateTime collectedAt, String amount) {

		Shipment shipment = new Shipment();

		shipment.setCodCollectedAt(collectedAt);
		shipment.setCodCollectionStatus(CodCollectionStatus.COLLECTED);
		shipment.setCodCollectedAmount(new BigDecimal(amount));

		return shipment;
	}

	private void mockEmptyDatabase(LocalDate startDate, LocalDate endDate) {

		LocalDateTime start = startDate.atStartOfDay();
		LocalDateTime end = endDate.plusDays(1).atStartOfDay();

		when(shipmentRepository.findByCreatedAtBetween(start, end)).thenReturn(List.of());

		when(onlinePaymentRepository.findByCreatedAtBetweenAndStatusIn(start, end,
				List.of(PaymentStatus.PAID, PaymentStatus.REFUNDED))).thenReturn(List.of());

		when(shipmentRepository.findByCodCollectedAtBetweenAndStatus(start, end, CodCollectionStatus.COLLECTED))
				.thenReturn(List.of());
	}

	@Test
	void shouldCalculateCorrectDailyTrends() {

		LocalDate start = LocalDate.of(2026, 12, 1);
		LocalDate end = LocalDate.of(2026, 12, 2);

		LocalDateTime firstDay = start.atTime(10, 30);
		LocalDateTime secondDay = end.atTime(12, 0);

		// Mock shipments
		when(shipmentRepository.findByCreatedAtBetween(start.atStartOfDay(), end.plusDays(1).atStartOfDay()))
				.thenReturn(List.of(createShipment(firstDay, ShipmentStatus.CREATED),
						createShipment(firstDay, ShipmentStatus.DELIVERED),
						createShipment(secondDay, ShipmentStatus.IN_TRANSIT)));

		// Mock online payments
		when(onlinePaymentRepository.findByCreatedAtBetweenAndStatusIn(start.atStartOfDay(),
				end.plusDays(1).atStartOfDay(), List.of(PaymentStatus.PAID, PaymentStatus.REFUNDED)))
				.thenReturn(List.of(createPayment(firstDay, "100.00", "0.00", RefundStatus.NONE),
						createPayment(secondDay, "200.00", "50.00", RefundStatus.PARTIALLY_REFUNDED)));

		// Mock COD collections
		when(shipmentRepository.findByCodCollectedAtBetweenAndStatus(start.atStartOfDay(),
				end.plusDays(1).atStartOfDay(), CodCollectionStatus.COLLECTED))
				.thenReturn(List.of(createCodCollection(firstDay, "500.00"), createCodCollection(secondDay, "300.00")));

		DateWiseTrendsDto result = trendsService.getDateWiseTrends(start, end);

		// Overall totals
		assertEquals(3, result.totalShipmentsCreated());
		assertEquals(2, result.totalSuccessfulOnlinePayments());

		assertEquals(0, new BigDecimal("300.00").compareTo(result.totalGrossOnlineRevenue()));

		assertEquals(0, new BigDecimal("50.00").compareTo(result.totalRefundedAmount()));

		assertEquals(0, new BigDecimal("250.00").compareTo(result.totalNetOnlineRevenue()));

		assertEquals(2, result.totalCodCollections());

		assertEquals(0, new BigDecimal("800.00").compareTo(result.totalCodCollectedAmount()));

		// Daily trends
		assertEquals(2, result.dailyTrends().size());

		// First day
		assertEquals(2, result.dailyTrends().get(0).shipmentsCreated());

		// Second day
		assertEquals(1, result.dailyTrends().get(1).shipmentsCreated());

		// 200 - 50 refund = 150 net revenue
		assertEquals(0, new BigDecimal("150.00").compareTo(result.dailyTrends().get(1).netOnlineRevenue()));

		assertEquals(0, new BigDecimal("300.00").compareTo(result.dailyTrends().get(1).codCollectedAmount()));
	}

	@Test
	void shouldReturnZeroValuesForDatesWithoutActivity() {

		LocalDate start = LocalDate.of(2026, 12, 1);
		LocalDate end = LocalDate.of(2026, 12, 3);

		mockEmptyDatabase(start, end);

		DateWiseTrendsDto result = trendsService.getDateWiseTrends(start, end);

		assertEquals(3, result.dailyTrends().size());

		assertEquals(0, result.totalShipmentsCreated());
		assertEquals(0, result.totalSuccessfulOnlinePayments());
		assertEquals(0, result.totalCodCollections());

		assertEquals(0, BigDecimal.ZERO.compareTo(result.totalNetOnlineRevenue()));

		result.dailyTrends().forEach(day -> {

			assertEquals(0, day.shipmentsCreated());
			assertEquals(0, day.successfulOnlinePayments());
			assertEquals(0, day.codCollections());

			assertEquals(0, BigDecimal.ZERO.compareTo(day.grossOnlineRevenue()));
		});
	}

	@Test
	void shouldRejectEndDateBeforeStartDate() {

		LocalDate start = LocalDate.of(2026, 12, 10);
		LocalDate end = LocalDate.of(2026, 12, 1);

		assertThrows(ResponseStatusException.class, () -> trendsService.getDateWiseTrends(start, end));

		verifyNoInteractions(shipmentRepository, onlinePaymentRepository);
	}

	@Test
	void shouldRejectDateRangeGreaterThan366Days() {

		LocalDate start = LocalDate.of(2025, 1, 1);
		LocalDate end = LocalDate.of(2026, 1, 2);

		assertThrows(ResponseStatusException.class, () -> trendsService.getDateWiseTrends(start, end));

		verifyNoInteractions(shipmentRepository, onlinePaymentRepository);
	}

	@Test
	void shouldRejectNullDates() {

		assertThrows(ResponseStatusException.class, () -> trendsService.getDateWiseTrends(null, LocalDate.now()));

		verifyNoInteractions(shipmentRepository, onlinePaymentRepository);
	}
}
