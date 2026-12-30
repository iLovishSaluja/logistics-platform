
package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.lovish.logistic.platform.dto.AdminDashboardAnalyticsDto;
import com.lovish.logistic.platform.enums.Role;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.repository.ShipmentRepository;
import com.lovish.logistic.platform.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class AdminDashboardAnalyticsServiceImplTest {

	@Mock
	private ShipmentRepository shipmentRepository;

	@Mock
	private UserRepository userRepository;

	@InjectMocks
	private AdminDashboardAnalyticsServiceImpl analyticsService;

	@Test
	void shouldReturnCorrectDashboardAnalytics() {

		when(shipmentRepository.count()).thenReturn(150L);

		when(shipmentRepository.countByStatus(ShipmentStatus.DELIVERED)).thenReturn(90L);

		when(shipmentRepository
				.countByStatusIn(List.of(ShipmentStatus.CREATED, ShipmentStatus.CONFIRMED, ShipmentStatus.PICKED_UP,
						ShipmentStatus.IN_TRANSIT, ShipmentStatus.OUT_FOR_DELIVERY, ShipmentStatus.PICKUP_FROM_HUB)))
				.thenReturn(45L);

		when(shipmentRepository.countByStatus(ShipmentStatus.FAILED_DELIVERY)).thenReturn(10L);

		when(userRepository.countByRole(Role.CUSTOMER)).thenReturn(120L);

		when(userRepository.countByRole(Role.DELIVERY_AGENT)).thenReturn(15L);

		AdminDashboardAnalyticsDto result = analyticsService.getDashboardAnalytics();

		assertEquals(150L, result.getTotalShipments());
		assertEquals(90L, result.getDeliveredShipments());
		assertEquals(45L, result.getPendingShipments());
		assertEquals(10L, result.getFailedShipments());
		assertEquals(120L, result.getTotalCustomers());
		assertEquals(15L, result.getTotalDeliveryAgents());
	}

	@Test
	void shouldReturnZeroWhenDatabaseHasNoRecords() {

		when(shipmentRepository.count()).thenReturn(0L);

		when(shipmentRepository.countByStatus(ShipmentStatus.DELIVERED)).thenReturn(0L);

		when(shipmentRepository.countByStatusIn(org.mockito.ArgumentMatchers.anyCollection())).thenReturn(0L);

		when(shipmentRepository.countByStatus(ShipmentStatus.FAILED_DELIVERY)).thenReturn(0L);

		when(userRepository.countByRole(Role.CUSTOMER)).thenReturn(0L);

		when(userRepository.countByRole(Role.DELIVERY_AGENT)).thenReturn(0L);

		AdminDashboardAnalyticsDto result = analyticsService.getDashboardAnalytics();

		assertEquals(0L, result.getTotalShipments());
		assertEquals(0L, result.getDeliveredShipments());
		assertEquals(0L, result.getPendingShipments());
		assertEquals(0L, result.getFailedShipments());
		assertEquals(0L, result.getTotalCustomers());
		assertEquals(0L, result.getTotalDeliveryAgents());
	}

	@Test
	void shouldExecuteAllRequiredRepositoryCountQueries() {

		when(shipmentRepository.count()).thenReturn(0L);
		when(shipmentRepository.countByStatus(ShipmentStatus.DELIVERED)).thenReturn(0L);

		when(shipmentRepository.countByStatusIn(org.mockito.ArgumentMatchers.anyCollection())).thenReturn(0L);

		when(shipmentRepository.countByStatus(ShipmentStatus.FAILED_DELIVERY)).thenReturn(0L);

		when(userRepository.countByRole(Role.CUSTOMER)).thenReturn(0L);

		when(userRepository.countByRole(Role.DELIVERY_AGENT)).thenReturn(0L);

		analyticsService.getDashboardAnalytics();

		verify(shipmentRepository).count();

		verify(shipmentRepository).countByStatus(ShipmentStatus.DELIVERED);

		verify(shipmentRepository).countByStatusIn(org.mockito.ArgumentMatchers.anyCollection());

		verify(shipmentRepository).countByStatus(ShipmentStatus.FAILED_DELIVERY);

		verify(userRepository).countByRole(Role.CUSTOMER);

		verify(userRepository).countByRole(Role.DELIVERY_AGENT);
	}
}
