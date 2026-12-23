
package com.lovish.logistic.platform.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.lovish.logistic.platform.dto.RatingRequestDto;
import com.lovish.logistic.platform.dto.RatingResponseDto;
import com.lovish.logistic.platform.entity.Rating;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.entity.User;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.repository.RatingRepository;
import com.lovish.logistic.platform.repository.ShipmentRepository;
import com.lovish.logistic.platform.repository.UserRepository;
import com.mongodb.DuplicateKeyException;

@Service
public class RatingService {

	private final RatingRepository ratingRepository;
	private final ShipmentRepository shipmentRepository;
	private final UserRepository userRepository;

	public RatingService(RatingRepository ratingRepository, ShipmentRepository shipmentRepository,
			UserRepository userRepository) {

		this.ratingRepository = ratingRepository;
		this.shipmentRepository = shipmentRepository;
		this.userRepository = userRepository;
	}

	// Get authenticated customer
	private User getAuthenticatedCustomer() {

		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
	}

	// Submit rating
	public RatingResponseDto submitRating(String shipmentId, RatingRequestDto request) {

		User customer = getAuthenticatedCustomer();

		// 1. Find shipment
		Shipment shipment = shipmentRepository.findById(shipmentId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Shipment not found"));

		// 2. Check shipment ownership
		if (!shipment.getCustomerId().equals(customer.getId())) {

			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You cannot rate another customer's shipment");
		}

		// 3. Check shipment delivery status
		if (shipment.getStatus() != ShipmentStatus.DELIVERED) {

			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only delivered shipments can be rated");
		}

		// 4. Prevent duplicate ratings
		if (ratingRepository.existsByShipmentId(shipmentId)) {

			throw new ResponseStatusException(HttpStatus.CONFLICT, "This shipment has already been rated");
		}

		// 5. Create rating
		Rating rating = new Rating(shipmentId, customer.getId(), request.stars(), request.feedback());

		Rating savedRating;

		try {
			savedRating = ratingRepository.save(rating);
		} catch (DuplicateKeyException ex) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "This shipment has already been rated");
		}

		return mapToResponse(savedRating);
	}

	// Get customer's ratings
	public List<RatingResponseDto> getMyRatings() {

		User customer = getAuthenticatedCustomer();

		return ratingRepository.findByCustomerId(customer.getId()).stream().map(this::mapToResponse).toList();
	}

	// Get rating for customer's own shipment
	public RatingResponseDto getShipmentRating(String shipmentId) {

		User customer = getAuthenticatedCustomer();

		Shipment shipment = shipmentRepository.findById(shipmentId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Shipment not found"));

		if (!shipment.getCustomerId().equals(customer.getId())) {

			throw new ResponseStatusException(HttpStatus.FORBIDDEN,
					"You cannot access another customer's shipment rating");
		}

		Rating rating = ratingRepository.findByShipmentId(shipmentId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rating not found"));

		return mapToResponse(rating);
	}

	// Admin: Get all ratings
	public List<RatingResponseDto> getAllRatings() {

		return ratingRepository.findAll().stream().map(this::mapToResponse).toList();
	}

	// Admin: Rating statistics
	public Map<String, Object> getRatingStatistics() {

		long totalRatings = ratingRepository.count();

		Map<Integer, Long> distribution = IntStream.rangeClosed(1, 5).boxed()
				.collect(Collectors.toMap(stars -> stars, ratingRepository::countByStars));

		double averageRating = totalRatings == 0 ? 0.0
				: IntStream.rangeClosed(1, 5).mapToLong(stars -> stars * ratingRepository.countByStars(stars)).sum()
						/ (double) totalRatings;

		return Map.of("totalRatings", totalRatings, "averageRating", Math.round(averageRating * 100.0) / 100.0,
				"distribution", distribution);
	}

	// Entity to DTO mapping
	private RatingResponseDto mapToResponse(Rating rating) {

		return new RatingResponseDto(rating.getId(), rating.getShipmentId(), rating.getCustomerId(), rating.getStars(),
				rating.getFeedback(), rating.getCreatedAt());
	}
}
