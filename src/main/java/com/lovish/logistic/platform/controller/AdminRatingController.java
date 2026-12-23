
package com.lovish.logistic.platform.controller;

import java.util.List;
import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.lovish.logistic.platform.dto.RatingResponseDto;
import com.lovish.logistic.platform.service.RatingService;

@RestController
@RequestMapping("/api/admin/ratings")
@PreAuthorize("hasRole('ADMIN')")
public class AdminRatingController {

	private final RatingService ratingService;

	public AdminRatingController(RatingService ratingService) {
		this.ratingService = ratingService;
	}

	// Get all customer ratings
	@GetMapping
	public List<RatingResponseDto> getAllRatings() {

		return ratingService.getAllRatings();
	}

	// Get rating statistics
	@GetMapping("/statistics")
	public Map<String, Object> getRatingStatistics() {

		return ratingService.getRatingStatistics();
	}
}
