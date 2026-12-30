
package com.lovish.logistic.platform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lovish.logistic.platform.dto.ShipmentAnalyticsDto;
import com.lovish.logistic.platform.service.ShipmentAnalyticsService;

@RestController
@RequestMapping("/api/admin/shipments")
@PreAuthorize("hasRole('ADMIN')")
public class AdminShipmentAnalyticsController {

	private final ShipmentAnalyticsService shipmentAnalyticsService;

	public AdminShipmentAnalyticsController(ShipmentAnalyticsService shipmentAnalyticsService) {

		this.shipmentAnalyticsService = shipmentAnalyticsService;
	}

	@GetMapping("/analytics")
	public ResponseEntity<ShipmentAnalyticsDto> getShipmentAnalytics() {

		ShipmentAnalyticsDto response = shipmentAnalyticsService.getShipmentAnalytics();

		return ResponseEntity.ok(response);
	}
}
