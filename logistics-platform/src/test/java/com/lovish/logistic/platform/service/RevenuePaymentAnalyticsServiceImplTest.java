
package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.lovish.logistic.platform.entity.OnlinePayment;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.enums.CodCollectionStatus;
import com.lovish.logistic.platform.enums.PaymentMethod;
import com.lovish.logistic.platform.enums.PaymentStatus;
import com.lovish.logistic.platform.enums.RefundStatus;
import com.lovish.logistic.platform.repository.OnlinePaymentRepository;
import com.lovish.logistic.platform.repository.ShipmentRepository;
import com.lovish.logistic.platform.dto.RevenuePaymentAnalyticsDto;

@ExtendWith(MockitoExtension.class)
class RevenuePaymentAnalyticsServiceImplTest {

	@Mock
	private OnlinePaymentRepository onlinePaymentRepository;

	@Mock
	private ShipmentRepository shipmentRepository;

	@InjectMocks
	private RevenuePaymentAnalyticsServiceImpl analyticsService;

	private OnlinePayment createPayment(PaymentStatus status, RefundStatus refundStatus, String amount,
			String refundedAmount) {

		OnlinePayment payment = new OnlinePayment();

		payment.setStatus(status);
		payment.setRefundStatus(refundStatus);
		payment.setAmount(new BigDecimal(amount));
		payment.setRefundedAmount(new BigDecimal(refundedAmount));

		return payment;
	}

	private Shipment createCodShipment(String collectedAmount) {

		Shipment shipment = new Shipment();

		shipment.setPaymentMethod(PaymentMethod.COD);
		shipment.setCodCollectionStatus(CodCollectionStatus.COLLECTED);
		shipment.setCodCollectedAmount(new BigDecimal(collectedAmount));

		return shipment;
	}

	private void mockEmptyDatabase() {

		when(onlinePaymentRepository.count()).thenReturn(0L);

		when(onlinePaymentRepository.countByStatus(PaymentStatus.PAID)).thenReturn(0L);

		when(onlinePaymentRepository.countByStatus(PaymentStatus.PENDING)).thenReturn(0L);

		when(onlinePaymentRepository.countByStatus(PaymentStatus.FAILED)).thenReturn(0L);

		when(onlinePaymentRepository.countByStatus(PaymentStatus.REFUNDED)).thenReturn(0L);

		when(onlinePaymentRepository.countByRefundStatus(RefundStatus.PENDING)).thenReturn(0L);

		when(onlinePaymentRepository.findByStatusIn(List.of(PaymentStatus.PAID, PaymentStatus.REFUNDED)))
				.thenReturn(List.of());

		when(shipmentRepository.countByPaymentMethod(PaymentMethod.ONLINE)).thenReturn(0L);

		when(shipmentRepository.countByPaymentMethod(PaymentMethod.COD)).thenReturn(0L);

		when(shipmentRepository.countByPaymentMethodAndCodCollectionStatus(PaymentMethod.COD,
				CodCollectionStatus.COLLECTED)).thenReturn(0L);

		when(shipmentRepository.countByPaymentMethodAndCodCollectionStatus(PaymentMethod.COD,
				CodCollectionStatus.PENDING)).thenReturn(0L);

		when(shipmentRepository.findByPaymentMethodAndCodCollectionStatus(PaymentMethod.COD,
				CodCollectionStatus.COLLECTED)).thenReturn(List.of());
	}

	@Test
	void shouldCalculateCorrectRevenueAndPaymentAnalytics() {

		when(onlinePaymentRepository.count()).thenReturn(5L);

		when(onlinePaymentRepository.countByStatus(PaymentStatus.PAID)).thenReturn(2L);

		when(onlinePaymentRepository.countByStatus(PaymentStatus.PENDING)).thenReturn(1L);

		when(onlinePaymentRepository.countByStatus(PaymentStatus.FAILED)).thenReturn(1L);

		when(onlinePaymentRepository.countByStatus(PaymentStatus.REFUNDED)).thenReturn(1L);

		when(onlinePaymentRepository.countByRefundStatus(RefundStatus.PENDING)).thenReturn(1L);

		List<OnlinePayment> payments = List.of(

				createPayment(PaymentStatus.PAID, RefundStatus.NONE, "100.00", "0.00"),

				createPayment(PaymentStatus.REFUNDED, RefundStatus.PROCESSED, "200.00", "200.00"),

				createPayment(PaymentStatus.PAID, RefundStatus.PARTIALLY_REFUNDED, "50.00", "25.00"));

		when(onlinePaymentRepository.findByStatusIn(List.of(PaymentStatus.PAID, PaymentStatus.REFUNDED)))
				.thenReturn(payments);

		when(shipmentRepository.countByPaymentMethod(PaymentMethod.ONLINE)).thenReturn(4L);

		when(shipmentRepository.countByPaymentMethod(PaymentMethod.COD)).thenReturn(3L);

		when(shipmentRepository.countByPaymentMethodAndCodCollectionStatus(PaymentMethod.COD,
				CodCollectionStatus.COLLECTED)).thenReturn(2L);

		when(shipmentRepository.countByPaymentMethodAndCodCollectionStatus(PaymentMethod.COD,
				CodCollectionStatus.PENDING)).thenReturn(1L);

		when(shipmentRepository.findByPaymentMethodAndCodCollectionStatus(PaymentMethod.COD,
				CodCollectionStatus.COLLECTED))
				.thenReturn(List.of(createCodShipment("500.00"), createCodShipment("700.00")));

		RevenuePaymentAnalyticsDto result = analyticsService.getRevenuePaymentAnalytics();

		// Transaction counts
		assertEquals(5L, result.getTotalOnlinePaymentTransactions());
		assertEquals(2L, result.getPaidOnlinePayments());
		assertEquals(1L, result.getPendingOnlinePayments());
		assertEquals(1L, result.getFailedOnlinePayments());
		assertEquals(1L, result.getRefundedOnlinePayments());
		assertEquals(1L, result.getPendingRefundTransactions());

		// Online revenue
		assertEquals(0, new BigDecimal("350.00").compareTo(result.getGrossOnlineRevenue()));

		assertEquals(0, new BigDecimal("225.00").compareTo(result.getTotalRefundedAmount()));

		assertEquals(0, new BigDecimal("125.00").compareTo(result.getNetOnlineRevenue()));

		// Payment method distribution
		assertEquals(4L, result.getTotalOnlineShipments());
		assertEquals(3L, result.getTotalCodShipments());

		assertEquals(4L, result.getPaymentMethodDistribution().get("ONLINE"));

		assertEquals(3L, result.getPaymentMethodDistribution().get("COD"));

		// COD collection
		assertEquals(2L, result.getCollectedCodShipments());
		assertEquals(1L, result.getPendingCodCollections());

		assertEquals(0, new BigDecimal("1200.00").compareTo(result.getTotalCodFundsCollected()));
	}

	@Test
	void shouldReturnZeroAnalyticsWhenDatabaseIsEmpty() {

		mockEmptyDatabase();

		RevenuePaymentAnalyticsDto result = analyticsService.getRevenuePaymentAnalytics();

		assertEquals(0L, result.getTotalOnlinePaymentTransactions());

		assertEquals(0L, result.getPaidOnlinePayments());
		assertEquals(0L, result.getPendingOnlinePayments());
		assertEquals(0L, result.getFailedOnlinePayments());
		assertEquals(0L, result.getRefundedOnlinePayments());

		assertEquals(0, BigDecimal.ZERO.compareTo(result.getGrossOnlineRevenue()));

		assertEquals(0, BigDecimal.ZERO.compareTo(result.getTotalRefundedAmount()));

		assertEquals(0, BigDecimal.ZERO.compareTo(result.getNetOnlineRevenue()));

		assertEquals(0L, result.getTotalOnlineShipments());
		assertEquals(0L, result.getTotalCodShipments());
		assertEquals(0L, result.getCollectedCodShipments());
		assertEquals(0L, result.getPendingCodCollections());

		assertEquals(0, BigDecimal.ZERO.compareTo(result.getTotalCodFundsCollected()));
	}

	@Test
	void shouldExecuteAllRequiredRepositoryQueries() {

		mockEmptyDatabase();

		analyticsService.getRevenuePaymentAnalytics();

		verify(onlinePaymentRepository).count();

		verify(onlinePaymentRepository).countByStatus(PaymentStatus.PAID);

		verify(onlinePaymentRepository).countByStatus(PaymentStatus.PENDING);

		verify(onlinePaymentRepository).countByStatus(PaymentStatus.FAILED);

		verify(onlinePaymentRepository).countByStatus(PaymentStatus.REFUNDED);

		verify(onlinePaymentRepository).countByRefundStatus(RefundStatus.PENDING);

		verify(onlinePaymentRepository).findByStatusIn(List.of(PaymentStatus.PAID, PaymentStatus.REFUNDED));

		verify(shipmentRepository).countByPaymentMethod(PaymentMethod.ONLINE);

		verify(shipmentRepository).countByPaymentMethod(PaymentMethod.COD);

		verify(shipmentRepository).findByPaymentMethodAndCodCollectionStatus(PaymentMethod.COD,
				CodCollectionStatus.COLLECTED);
	}
}
