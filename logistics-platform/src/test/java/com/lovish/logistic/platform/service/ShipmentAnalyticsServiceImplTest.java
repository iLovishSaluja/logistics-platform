
package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.EnumMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.lovish.logistic.platform.dto.ShipmentAnalyticsDto;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.repository.ShipmentRepository;

@ExtendWith(MockitoExtension.class)
class ShipmentAnalyticsServiceImplTest {

	@Mock
	private ShipmentRepository shipmentRepository;

	@InjectMocks
	private ShipmentAnalyticsServiceImpl shipmentAnalyticsService;

	private Map<ShipmentStatus, Long> statusCounts;

	@BeforeEach
	void setUp() {

		statusCounts = new EnumMap<>(ShipmentStatus.class);

		for (ShipmentStatus status : ShipmentStatus.values()) {
			statusCounts.put(status, 0L);
		}
	}

	private void mockStatusCounts() {

		when(shipmentRepository.countByStatus(org.mockito.ArgumentMatchers.any(ShipmentStatus.class)))
				.thenAnswer(invocation -> {

					ShipmentStatus status = invocation.getArgument(0);

					return statusCounts.get(status);
				});
	}

	@Test
	void shouldReturnCorrectShipmentAnalytics() {

		statusCounts.put(ShipmentStatus.CREATED, 10L);
		statusCounts.put(ShipmentStatus.CONFIRMED, 5L);
		statusCounts.put(ShipmentStatus.PICKED_UP, 5L);
		statusCounts.put(ShipmentStatus.IN_TRANSIT, 10L);
		statusCounts.put(ShipmentStatus.OUT_FOR_DELIVERY, 10L);
		statusCounts.put(ShipmentStatus.DELIVERED, 50L);
		statusCounts.put(ShipmentStatus.FAILED_DELIVERY, 5L);
		statusCounts.put(ShipmentStatus.PICKUP_FROM_HUB, 2L);
		statusCounts.put(ShipmentStatus.CANCELLED, 2L);
		statusCounts.put(ShipmentStatus.RETURNED, 1L);

		when(shipmentRepository.count()).thenReturn(100L);

		mockStatusCounts();

		ShipmentAnalyticsDto result = shipmentAnalyticsService.getShipmentAnalytics();

		assertEquals(100L, result.getTotalShipments());

		assertEquals(10, result.getShipmentStatusDistribution().size());

		assertEquals(50L, result.getDeliveredShipments());

		assertEquals(42L, result.getActiveShipments());

		assertEquals(5L, result.getFailedShipments());

		assertEquals(2L, result.getCancelledShipments());

		assertEquals(1L, result.getReturnedShipments());

		assertEquals("50.00", result.getDeliverySuccessRate().toPlainString());

		assertEquals("5.00", result.getFailureRate().toPlainString());

		assertEquals("2.00", result.getCancellationRate().toPlainString());
	}

	@Test
	void shouldReturnZeroAnalyticsWhenNoShipmentsExist() {

		when(shipmentRepository.count()).thenReturn(0L);

		mockStatusCounts();

		ShipmentAnalyticsDto result = shipmentAnalyticsService.getShipmentAnalytics();

		assertEquals(0L, result.getTotalShipments());
		assertEquals(0L, result.getDeliveredShipments());
		assertEquals(0L, result.getActiveShipments());
		assertEquals(0L, result.getFailedShipments());
		assertEquals(0L, result.getCancelledShipments());
		assertEquals(0L, result.getReturnedShipments());

		assertEquals("0.00", result.getDeliverySuccessRate().toPlainString());

		assertEquals("0.00", result.getFailureRate().toPlainString());

		assertEquals("0.00", result.getCancellationRate().toPlainString());

		assertEquals(10, result.getShipmentStatusDistribution().size());
	}

	@Test
	void shouldQueryAllShipmentStatuses() {

		when(shipmentRepository.count()).thenReturn(0L);

		mockStatusCounts();

		shipmentAnalyticsService.getShipmentAnalytics();

		verify(shipmentRepository).count();

		verify(shipmentRepository, times(10)).countByStatus(org.mockito.ArgumentMatchers.any(ShipmentStatus.class));
	}
}
