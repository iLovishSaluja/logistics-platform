package com.lovish.logistic.platform.dto;

import java.time.LocalDate;

import com.lovish.logistic.platform.enums.Priority;
import com.lovish.logistic.platform.enums.ShipmentStatus;

public record ShipmentFilter(ShipmentStatus status, LocalDate fromDate, LocalDate toDate, String customerId,
		String agentId, String hubId, Priority priority, String trackingNumber) {
}