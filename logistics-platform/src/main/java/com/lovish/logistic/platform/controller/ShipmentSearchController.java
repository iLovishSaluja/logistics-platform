package com.lovish.logistic.platform.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lovish.logistic.platform.dto.PageResponse;
import com.lovish.logistic.platform.dto.ShipmentFilter;
import com.lovish.logistic.platform.dto.ShipmentSummaryDto;
import com.lovish.logistic.platform.enums.Priority;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.service.ShipmentSearchService;

@RestController
public class ShipmentSearchController {

	private final ShipmentSearchService searchService;

	public ShipmentSearchController(ShipmentSearchService searchService) {
		this.searchService = searchService;
	}

	@GetMapping("/api/shipments/my")
	public PageResponse<ShipmentSummaryDto> getMyShipments(Authentication authentication,
			@RequestParam(name = "status", required = false) ShipmentStatus status,
			@RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "10") int size) {

		return searchService.searchMine(authentication.getName(), status, page, size);
	}

	@GetMapping("/api/admin/shipments")
	@PreAuthorize("hasRole('ADMIN')")
	public PageResponse<ShipmentSummaryDto> searchShipments(
			@RequestParam(name = "status", required = false) ShipmentStatus status,
			@RequestParam(name = "fromDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
			@RequestParam(name = "toDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
			@RequestParam(name = "customerId", required = false) String customerId,
			@RequestParam(name = "agentId", required = false) String agentId,
			@RequestParam(name = "hubId", required = false) String hubId,
			@RequestParam(name = "priority", required = false) Priority priority,
			@RequestParam(name = "trackingNumber", required = false) String trackingNumber,
			@RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "10") int size) {

		ShipmentFilter filter = new ShipmentFilter(status, fromDate, toDate, customerId, agentId, hubId, priority,
				trackingNumber);

		return searchService.search(filter, page, size);
	}
}