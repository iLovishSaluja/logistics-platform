
package com.lovish.logistic.platform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lovish.logistic.platform.dto.RevenuePaymentAnalyticsDto;
import com.lovish.logistic.platform.service.RevenuePaymentAnalyticsService;

@RestController
@RequestMapping("/api/admin/payments")
@PreAuthorize("hasRole('ADMIN')")
public class AdminRevenuePaymentAnalyticsController {

	private final RevenuePaymentAnalyticsService analyticsService;

	public AdminRevenuePaymentAnalyticsController(RevenuePaymentAnalyticsService analyticsService) {

		this.analyticsService = analyticsService;
	}

	@GetMapping("/analytics")
	public ResponseEntity<RevenuePaymentAnalyticsDto> getAnalytics() {

		RevenuePaymentAnalyticsDto response = analyticsService.getRevenuePaymentAnalytics();

		return ResponseEntity.ok(response);
	}
}
