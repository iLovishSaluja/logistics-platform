
package com.lovish.logistic.platform.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.lovish.logistic.platform.dto.RevenuePaymentAnalyticsDto;
import com.lovish.logistic.platform.entity.OnlinePayment;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.enums.CodCollectionStatus;
import com.lovish.logistic.platform.enums.PaymentMethod;
import com.lovish.logistic.platform.enums.PaymentStatus;
import com.lovish.logistic.platform.enums.RefundStatus;
import com.lovish.logistic.platform.repository.OnlinePaymentRepository;
import com.lovish.logistic.platform.repository.ShipmentRepository;

@Service
public class RevenuePaymentAnalyticsServiceImpl implements RevenuePaymentAnalyticsService {

	private final OnlinePaymentRepository onlinePaymentRepository;
	private final ShipmentRepository shipmentRepository;

	public RevenuePaymentAnalyticsServiceImpl(OnlinePaymentRepository onlinePaymentRepository,
			ShipmentRepository shipmentRepository) {

		this.onlinePaymentRepository = onlinePaymentRepository;
		this.shipmentRepository = shipmentRepository;
	}

	@Override
	public RevenuePaymentAnalyticsDto getRevenuePaymentAnalytics() {

		// Online payment transaction counts
		long totalOnlinePaymentTransactions = onlinePaymentRepository.count();

		long paidOnlinePayments = onlinePaymentRepository.countByStatus(PaymentStatus.PAID);

		long pendingOnlinePayments = onlinePaymentRepository.countByStatus(PaymentStatus.PENDING);

		long failedOnlinePayments = onlinePaymentRepository.countByStatus(PaymentStatus.FAILED);

		long refundedOnlinePayments = onlinePaymentRepository.countByStatus(PaymentStatus.REFUNDED);

		long pendingRefundTransactions = onlinePaymentRepository.countByRefundStatus(RefundStatus.PENDING);

		// Calculate gross online revenue and actual refunds
		BigDecimal grossOnlineRevenue = BigDecimal.ZERO;
		BigDecimal totalRefundedAmount = BigDecimal.ZERO;

		List<OnlinePayment> successfulPayments = onlinePaymentRepository
				.findByStatusIn(List.of(PaymentStatus.PAID, PaymentStatus.REFUNDED));

		for (OnlinePayment payment : successfulPayments) {

			if (payment.getAmount() != null) {
				grossOnlineRevenue = grossOnlineRevenue.add(payment.getAmount());
			}

			RefundStatus refundStatus = payment.getRefundStatus();

			boolean refundCompleted = refundStatus == RefundStatus.PROCESSED
					|| refundStatus == RefundStatus.PARTIALLY_REFUNDED;

			if (refundCompleted && payment.getRefundedAmount() != null) {

				totalRefundedAmount = totalRefundedAmount.add(payment.getRefundedAmount());
			}
		}

		BigDecimal netOnlineRevenue = grossOnlineRevenue.subtract(totalRefundedAmount);

		// Keep monetary values at two decimal places
		grossOnlineRevenue = normalizeAmount(grossOnlineRevenue);
		totalRefundedAmount = normalizeAmount(totalRefundedAmount);
		netOnlineRevenue = normalizeAmount(netOnlineRevenue);

		// Payment method distribution: shipment counts
		long totalOnlineShipments = shipmentRepository.countByPaymentMethod(PaymentMethod.ONLINE);

		long totalCodShipments = shipmentRepository.countByPaymentMethod(PaymentMethod.COD);

		Map<String, Long> paymentMethodDistribution = new LinkedHashMap<>();

		paymentMethodDistribution.put("ONLINE", totalOnlineShipments);
		paymentMethodDistribution.put("COD", totalCodShipments);

		// COD collection analytics
		long collectedCodShipments = shipmentRepository.countByPaymentMethodAndCodCollectionStatus(PaymentMethod.COD,
				CodCollectionStatus.COLLECTED);

		long pendingCodCollections = shipmentRepository.countByPaymentMethodAndCodCollectionStatus(PaymentMethod.COD,
				CodCollectionStatus.PENDING);

		BigDecimal totalCodFundsCollected = BigDecimal.ZERO;

		List<Shipment> collectedCodRecords = shipmentRepository
				.findByPaymentMethodAndCodCollectionStatus(PaymentMethod.COD, CodCollectionStatus.COLLECTED);

		for (Shipment shipment : collectedCodRecords) {

			if (shipment.getCodCollectedAmount() != null) {

				totalCodFundsCollected = totalCodFundsCollected.add(shipment.getCodCollectedAmount());
			}
		}

		totalCodFundsCollected = normalizeAmount(totalCodFundsCollected);

		return new RevenuePaymentAnalyticsDto(totalOnlinePaymentTransactions, paidOnlinePayments, pendingOnlinePayments,
				failedOnlinePayments, refundedOnlinePayments, pendingRefundTransactions, grossOnlineRevenue,
				totalRefundedAmount, netOnlineRevenue, totalOnlineShipments, totalCodShipments, collectedCodShipments,
				pendingCodCollections, totalCodFundsCollected, paymentMethodDistribution);
	}

	private BigDecimal normalizeAmount(BigDecimal amount) {

		return amount.setScale(2, RoundingMode.HALF_UP);
	}
}
