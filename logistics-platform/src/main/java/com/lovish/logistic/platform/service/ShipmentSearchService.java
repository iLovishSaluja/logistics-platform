package com.lovish.logistic.platform.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import com.lovish.logistic.platform.dto.PageResponse;
import com.lovish.logistic.platform.dto.ShipmentFilter;
import com.lovish.logistic.platform.dto.ShipmentSummaryDto;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.exception.BadRequestException;
import com.lovish.logistic.platform.exception.ResourceNotFoundException;
import com.lovish.logistic.platform.mapper.ShipmentMapper;
import com.lovish.logistic.platform.repository.UserRepository;

@Service
public class ShipmentSearchService {

	private static final int MAX_SIZE = 100;

	private final MongoTemplate mongoTemplate;
	private final ShipmentMapper shipmentMapper;
	private final UserRepository userRepository;

	public ShipmentSearchService(MongoTemplate mongoTemplate, ShipmentMapper shipmentMapper,
			UserRepository userRepository) {
		this.mongoTemplate = mongoTemplate;
		this.shipmentMapper = shipmentMapper;
		this.userRepository = userRepository;
	}

	public PageResponse<ShipmentSummaryDto> searchMine(String username, ShipmentStatus status, int page, int size) {
		String customerId = userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found")).getId();

		return search(new ShipmentFilter(status, null, null, customerId, null, null, null, null), page, size);
	}

	public PageResponse<ShipmentSummaryDto> search(ShipmentFilter filter, int page, int size) {
		if (page < 0) {
			throw new BadRequestException("page cannot be negative");
		}
		if (size < 1 || size > MAX_SIZE) {
			throw new BadRequestException("size must be between 1 and " + MAX_SIZE);
		}
		if (filter.fromDate() != null && filter.toDate() != null && filter.fromDate().isAfter(filter.toDate())) {
			throw new BadRequestException("fromDate cannot be after toDate");
		}

		Query query = buildQuery(filter);
		long total = mongoTemplate.count(query, Shipment.class);

		query.with(Sort.by(Sort.Direction.DESC, "createdAt", "id")).skip((long) page * size).limit(size);

		// Fetch only what the summary needs (no tracking history, addresses or OTP
		// data)
		query.fields().include("id", "trackingNumber", "status", "assignmentStatus", "priority", "cost", "createdAt");

		List<ShipmentSummaryDto> content = mongoTemplate.find(query, Shipment.class).stream()
				.map(shipmentMapper::toSummaryDto).toList();

		long totalPages = (total + size - 1) / size;

		return new PageResponse<>(content, page, size, total, totalPages);
	}

	private Query buildQuery(ShipmentFilter filter) {
		List<Criteria> criteria = new ArrayList<>();

		addEquals(criteria, "status", filter.status());
		addEquals(criteria, "priority", filter.priority());
		addEquals(criteria, "customerId", clean(filter.customerId()));
		addEquals(criteria, "assignedDeliveryAgentId", clean(filter.agentId()));

		String trackingNumber = clean(filter.trackingNumber());
		if (trackingNumber != null) {
			// Stored in upper case, so an exact match can use the index
			addEquals(criteria, "trackingNumber", trackingNumber.toUpperCase());
		}

		String hubId = clean(filter.hubId());
		if (hubId != null) {
			criteria.add(new Criteria().orOperator(Criteria.where("currentHubId").is(hubId),
					Criteria.where("destinationHubId").is(hubId)));
		}

		if (filter.fromDate() != null || filter.toDate() != null) {
			Criteria createdAt = Criteria.where("createdAt");
			if (filter.fromDate() != null) {
				createdAt.gte(filter.fromDate().atStartOfDay());
			}
			if (filter.toDate() != null) {
				createdAt.lt(filter.toDate().plusDays(1).atStartOfDay());
			}
			criteria.add(createdAt);
		}

		Query query = new Query();
		if (!criteria.isEmpty()) {
			query.addCriteria(new Criteria().andOperator(criteria));
		}
		return query;
	}

	private void addEquals(List<Criteria> criteria, String field, Object value) {
		if (value != null) {
			criteria.add(Criteria.where(field).is(value));
		}
	}

	private String clean(String value) {
		return value == null || value.isBlank() ? null : value.trim();
	}
}