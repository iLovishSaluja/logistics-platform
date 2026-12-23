
package com.lovish.logistic.platform.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.lovish.logistic.platform.dto.ShipmentAnalyticsDto;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.repository.ShipmentRepository;

@Service
public class ShipmentAnalyticsServiceImpl implements ShipmentAnalyticsService {

	private final ShipmentRepository shipmentRepository;

	public ShipmentAnalyticsServiceImpl(ShipmentRepository shipmentRepository) {

		this.shipmentRepository = shipmentRepository;
	}

	@Override
	public ShipmentAnalyticsDto getShipmentAnalytics() {

		// Total shipments
		long totalShipments = shipmentRepository.count();

		// Status-wise distribution
		Map<String, Long> statusDistribution = new LinkedHashMap<>();

		for (ShipmentStatus status : ShipmentStatus.values()) {

			long count = shipmentRepository.countByStatus(status);

			statusDistribution.put(status.name(), count);
		}

		// Delivered shipments
		long deliveredShipments = statusDistribution.get(ShipmentStatus.DELIVERED.name());

		// Active shipment statuses
		List<ShipmentStatus> activeStatuses = Arrays.asList(ShipmentStatus.CREATED, ShipmentStatus.CONFIRMED,
				ShipmentStatus.PICKED_UP, ShipmentStatus.IN_TRANSIT, ShipmentStatus.OUT_FOR_DELIVERY,
				ShipmentStatus.PICKUP_FROM_HUB);

		long activeShipments = activeStatuses.stream().mapToLong(status -> statusDistribution.get(status.name())).sum();

		// Failed shipments
		long failedShipments = statusDistribution.get(ShipmentStatus.FAILED_DELIVERY.name());

		// Cancelled shipments
		long cancelledShipments = statusDistribution.get(ShipmentStatus.CANCELLED.name());

		// Returned shipments
		long returnedShipments = statusDistribution.get(ShipmentStatus.RETURNED.name());

		// Calculate percentage rates
		BigDecimal deliverySuccessRate = calculateRate(deliveredShipments, totalShipments);

		BigDecimal failureRate = calculateRate(failedShipments, totalShipments);

		BigDecimal cancellationRate = calculateRate(cancelledShipments, totalShipments);

		return new ShipmentAnalyticsDto(totalShipments, statusDistribution, deliveredShipments, activeShipments,
				failedShipments, cancelledShipments, returnedShipments, deliverySuccessRate, failureRate,
				cancellationRate);
	}

	private BigDecimal calculateRate(long count, long total) {

		if (total == 0) {
			return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
		}

		return BigDecimal.valueOf(count).multiply(BigDecimal.valueOf(100)).divide(BigDecimal.valueOf(total), 2,
				RoundingMode.HALF_UP);
	}
}
