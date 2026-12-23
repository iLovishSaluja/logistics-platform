
package com.lovish.logistic.platform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lovish.logistic.platform.dto.AdminDashboardAnalyticsDto;
import com.lovish.logistic.platform.service.AdminDashboardAnalyticsService;

@RestController
@RequestMapping("/api/admin/dashboard")
@PreAuthorize("hasRole('ADMIN')")
public class AdminDashboardAnalyticsController {

	private final AdminDashboardAnalyticsService analyticsService;

	public AdminDashboardAnalyticsController(AdminDashboardAnalyticsService analyticsService) {

		this.analyticsService = analyticsService;
	}

	@GetMapping("/analytics")
	public ResponseEntity<AdminDashboardAnalyticsDto> getDashboardAnalytics() {

		AdminDashboardAnalyticsDto response = analyticsService.getDashboardAnalytics();

		return ResponseEntity.ok(response);
	}
}
