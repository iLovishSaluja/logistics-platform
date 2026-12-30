
package com.lovish.logistic.platform.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lovish.logistic.platform.dto.DateWiseTrendsDto;
import com.lovish.logistic.platform.service.DateWiseTrendsService;

@RestController
@RequestMapping("/api/admin/analytics")
@PreAuthorize("hasRole('ADMIN')")
public class AdminDateWiseTrendsController {

	private final DateWiseTrendsService dateWiseTrendsService;

	public AdminDateWiseTrendsController(DateWiseTrendsService dateWiseTrendsService) {

		this.dateWiseTrendsService = dateWiseTrendsService;
	}

	@GetMapping("/date-wise-trends")
	public ResponseEntity<DateWiseTrendsDto> getDateWiseTrends(

			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,

			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

		DateWiseTrendsDto response = dateWiseTrendsService.getDateWiseTrends(startDate, endDate);

		return ResponseEntity.ok(response);
	}
}