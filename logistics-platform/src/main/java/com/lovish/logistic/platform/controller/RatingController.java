
package com.lovish.logistic.platform.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.lovish.logistic.platform.dto.RatingRequestDto;
import com.lovish.logistic.platform.dto.RatingResponseDto;
import com.lovish.logistic.platform.service.RatingService;

@RestController
@RequestMapping("/api/customer/ratings")
@PreAuthorize("hasRole('CUSTOMER')")
public class RatingController {

	private final RatingService ratingService;

	public RatingController(RatingService ratingService) {
		this.ratingService = ratingService;
	}

	// Submit rating
	@PostMapping("/{shipmentId}")
	@ResponseStatus(HttpStatus.CREATED)
	public RatingResponseDto submitRating(@PathVariable String shipmentId,
			@Valid @RequestBody RatingRequestDto request) {

		return ratingService.submitRating(shipmentId, request);
	}

	// Get my ratings
	@GetMapping("/my")
	public List<RatingResponseDto> getMyRatings() {

		return ratingService.getMyRatings();
	}

	// Get rating of my shipment
	@GetMapping("/shipment/{shipmentId}")
	public RatingResponseDto getShipmentRating(@PathVariable String shipmentId) {

		return ratingService.getShipmentRating(shipmentId);
	}
}
