
package com.lovish.logistic.platform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lovish.logistic.platform.dto.AdminDashboardAnalyticsDto;
import com.lovish.logistic.platform.enums.Role;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.repository.ShipmentRepository;
import com.lovish.logistic.platform.repository.UserRepository;

@Service
public class AdminDashboardAnalyticsServiceImpl implements AdminDashboardAnalyticsService {

	private final ShipmentRepository shipmentRepository;
	private final UserRepository userRepository;

	public AdminDashboardAnalyticsServiceImpl(ShipmentRepository shipmentRepository, UserRepository userRepository) {

		this.shipmentRepository = shipmentRepository;
		this.userRepository = userRepository;
	}

	@Override
	public AdminDashboardAnalyticsDto getDashboardAnalytics() {

		// Total shipments
		long totalShipments = shipmentRepository.count();

		// Delivered shipments
		long deliveredShipments = shipmentRepository.countByStatus(ShipmentStatus.DELIVERED);

		// Pending / active shipments
		List<ShipmentStatus> pendingStatuses = List.of(ShipmentStatus.CREATED, ShipmentStatus.CONFIRMED,
				ShipmentStatus.PICKED_UP, ShipmentStatus.IN_TRANSIT, ShipmentStatus.OUT_FOR_DELIVERY,
				ShipmentStatus.PICKUP_FROM_HUB);

		long pendingShipments = shipmentRepository.countByStatusIn(pendingStatuses);

		// Failed shipments
		long failedShipments = shipmentRepository.countByStatus(ShipmentStatus.FAILED_DELIVERY);

		// Total customers
		long totalCustomers = userRepository.countByRole(Role.CUSTOMER);

		// Total delivery agents
		long totalDeliveryAgents = userRepository.countByRole(Role.DELIVERY_AGENT);

		return new AdminDashboardAnalyticsDto(totalShipments, deliveredShipments, pendingShipments, failedShipments,
				totalCustomers, totalDeliveryAgents);
	}
}
