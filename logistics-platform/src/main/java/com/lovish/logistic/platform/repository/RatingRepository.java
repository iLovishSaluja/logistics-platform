
package com.lovish.logistic.platform.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.lovish.logistic.platform.entity.Rating;

public interface RatingRepository extends MongoRepository<Rating, String> {

	boolean existsByShipmentId(String shipmentId);

	Optional<Rating> findByShipmentId(String shipmentId);

	List<Rating> findByCustomerId(String customerId);

	long countByStars(Integer stars);
}
