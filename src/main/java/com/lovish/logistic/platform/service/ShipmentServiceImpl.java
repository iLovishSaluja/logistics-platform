package com.lovish.logistic.platform.service;

import java.util.Map;

import com.lovish.logistic.platform.enums.AuditAction;
import com.lovish.logistic.platform.enums.AuditEntityType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.lovish.logistic.platform.dto.PriceEstimateRequestDto;
import com.lovish.logistic.platform.dto.PriceEstimateResponseDto;
import com.lovish.logistic.platform.dto.ShipmentCreateRequestDto;
import com.lovish.logistic.platform.dto.ShipmentResponseDto;
import com.lovish.logistic.platform.dto.ShipmentSummaryDto;
import com.lovish.logistic.platform.dto.ShipmentTrackingResponseDto;
import com.lovish.logistic.platform.dto.ShipmentUpdateRequestDto;
import com.lovish.logistic.platform.dto.TrackingHistoryDto;
import com.lovish.logistic.platform.entity.Hub;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.entity.TrackingHistory;
import com.lovish.logistic.platform.entity.User;
import com.lovish.logistic.platform.enums.CodCollectionStatus;
import com.lovish.logistic.platform.enums.PaymentMethod;
import com.lovish.logistic.platform.enums.PaymentPayer;
import com.lovish.logistic.platform.enums.PaymentStatus;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.enums.ShipmentType;
import com.lovish.logistic.platform.exception.BadRequestException;
import com.lovish.logistic.platform.exception.ResourceNotFoundException;
import com.lovish.logistic.platform.exception.UnauthorizedException;
import com.lovish.logistic.platform.mapper.ShipmentMapper;
import com.lovish.logistic.platform.repository.HubRepository;
import com.lovish.logistic.platform.repository.ShipmentRepository;
import com.lovish.logistic.platform.repository.UserRepository;

@Service
public class ShipmentServiceImpl implements ShipmentService {

	private final ShipmentRepository shipmentRepository;
	private final ShipmentMapper shipmentMapper;
	private final UserRepository userRepository;
	private final PricingService pricingService;
	private final ShipmentStatusService shipmentStatusService;
	private final HubRepository hubRepository;
	private final InvoiceService invoiceService;
	private final AutomaticAssignmentService automaticAssignmentService;
	private final ShipmentNotificationService shipmentNotificationService;
	private final AuditLogService auditLogService;

	public ShipmentServiceImpl(ShipmentRepository shipmentRepository, ShipmentMapper shipmentMapper,
			UserRepository userRepository, PricingService pricingService, ShipmentStatusService shipmentStatusService,
			HubRepository hubRepository, InvoiceService invoiceService,
			AutomaticAssignmentService automaticAssignmentService,
			ShipmentNotificationService shipmentNotificationService, AuditLogService auditLogService) {
		super();
		this.shipmentRepository = shipmentRepository;
		this.shipmentMapper = shipmentMapper;
		this.userRepository = userRepository;
		this.pricingService = pricingService;
		this.shipmentStatusService = shipmentStatusService;
		this.hubRepository = hubRepository;
		this.invoiceService = invoiceService;
		this.automaticAssignmentService = automaticAssignmentService;
		this.shipmentNotificationService = shipmentNotificationService;
		this.auditLogService = auditLogService;
	}

	@Override
	public ShipmentResponseDto createShipment(ShipmentCreateRequestDto request) {

		Shipment shipment = shipmentMapper.toEntity(request);

		// Validate shipment type and payment payer
		if (request.getShipmentType() == ShipmentType.P2P) {

			if (request.getPaymentPayer() != PaymentPayer.SENDER
					&& request.getPaymentPayer() != PaymentPayer.RECEIVER) {
				throw new BadRequestException("P2P shipments must have SENDER or RECEIVER as payment payer");
			}

		} else if (request.getShipmentType() == ShipmentType.COMPANY_TO_PERSON) {

			if (request.getPaymentPayer() != PaymentPayer.RECEIVER) {
				throw new BadRequestException("Company-to-person shipments must be paid by the receiver");
			}

		} else {
			throw new BadRequestException("Valid shipment type is required");
		}

		// Validate payment method and COD amount
		if (request.getPaymentMethod() == PaymentMethod.ONLINE && request.getCodAmount() != null
				&& request.getCodAmount().compareTo(BigDecimal.ZERO) > 0) {
			throw new BadRequestException("COD amount must not be provided for online payment");
		}

		if (request.getPaymentMethod() == PaymentMethod.COD
				&& (request.getCodAmount() == null || request.getCodAmount().compareTo(BigDecimal.ZERO) <= 0)) {
			throw new BadRequestException("COD amount is required for COD payment");
		}

		if (request.getPaymentMethod() == PaymentMethod.COD) {
			shipment.setCodCollectionStatus(CodCollectionStatus.PENDING);
		} else {
			shipment.setCodCollectionStatus(CodCollectionStatus.NOT_APPLICABLE);
		}

		String customerId = getCurrentUserId();

		// Find origin hub using sender city
		String senderCity = request.getSenderAddress().getCity();

		Hub originHub = hubRepository.findByAddressCityIgnoreCaseAndActiveTrue(senderCity)
				.orElseThrow(() -> new BadRequestException("No active hub found for sender city: " + senderCity));

		// Find destination hub using receiver city
		String receiverCity = request.getReceiverAddress().getCity();

		Hub destinationHub = hubRepository.findByAddressCityIgnoreCaseAndActiveTrue(receiverCity)
				.orElseThrow(() -> new BadRequestException("No active hub found for receiver city: " + receiverCity));

		shipment.setTrackingNumber(generateTrackingNumber());
		shipment.setCustomerId(customerId);
		shipment.setStatus(ShipmentStatus.CREATED);

		// Automatically determined hubs
		shipment.setCurrentHubId(originHub.getId());
		shipment.setDestinationHubId(destinationHub.getId());

		// No delivery agent assigned yet
		shipment.setAssignedDeliveryAgentId(null);
		shipment.setAssignmentStatus(null);

		// Add initial tracking event
		addTrackingEvent(shipment, ShipmentStatus.CREATED, shipment.getSenderAddress().getCity(), "Shipment created",
				customerId, null);

		// Calculate shipping cost without any COD handling charge
		BigDecimal shippingCost = pricingService.calculatePrice(request.getPackageDetails().getWeight(),
				request.getDistanceKm(), request.getPriority(), false);

		shipment.setShippingCost(shippingCost);
		shipment.setPaymentStatus(PaymentStatus.PENDING);

		// Retain the existing cost field for backward compatibility
		shipment.setCost(shippingCost);

		LocalDateTime now = LocalDateTime.now();

		shipment.setCreatedAt(now);
		shipment.setUpdatedAt(now);

		// Save shipment
		Shipment savedShipment = shipmentRepository.save(shipment);

		auditLogService.logActivitySafely(AuditAction.SHIPMENT_CREATED, AuditEntityType.SHIPMENT, savedShipment.getId(),
				"Customer created a new shipment",
				Map.of("trackingNumber", savedShipment.getTrackingNumber(), "customerId", savedShipment.getCustomerId(),
						"status", savedShipment.getStatus().name(), "originHubId", savedShipment.getCurrentHubId(),
						"destinationHubId", savedShipment.getDestinationHubId()));

		// PART 2: Notify the customer after successful shipment creation
		shipmentNotificationService.shipmentCreated(savedShipment.getCustomerId(), savedShipment.getId(),
				savedShipment.getTrackingNumber());

		// Automatically assign a delivery agent if enabled for the hub
		automaticAssignmentService.automaticallyAssignShipment(savedShipment.getId());

		// Fetch the latest shipment after automatic assignment
		Shipment updatedShipment = shipmentRepository.findById(savedShipment.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Shipment not found after automatic assignment"));

		return shipmentMapper.toResponseDto(updatedShipment);
	}

	@Override
	public ShipmentResponseDto getShipmentById(String id) {

		Shipment shipment = shipmentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Shipment not found with id: " + id));

		return shipmentMapper.toResponseDto(shipment);
	}

	@Override
	public ShipmentResponseDto getShipmentByTrackingNumber(String trackingNumber) {

		Shipment shipment = shipmentRepository.findByTrackingNumberIgnoreCase(trackingNumber).orElseThrow(
				() -> new ResourceNotFoundException("Shipment not found with tracking number: " + trackingNumber));

		return shipmentMapper.toResponseDto(shipment);
	}

	@Override
	public List<ShipmentSummaryDto> getMyShipments() {

		String customerId = getCurrentUserId();

		List<Shipment> shipments = shipmentRepository.findByCustomerId(customerId);

		return shipments.stream().map(shipmentMapper::toSummaryDto).toList();
	}

	@Override
	public ShipmentResponseDto updateShipment(String id, ShipmentUpdateRequestDto request) {

		Shipment shipment = shipmentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Shipment not found with id: " + id));

		String currentUserId = getCurrentUserId();

		if (!shipment.getCustomerId().equals(currentUserId)) {

			throw new UnauthorizedException("You are not authorized to update this shipment");
		}

		if (shipment.getStatus() != ShipmentStatus.CREATED && shipment.getStatus() != ShipmentStatus.CONFIRMED) {

			throw new BadRequestException("Shipment cannot be updated after pickup");
		}

		shipmentMapper.updateEntity(shipment, request);

		shipment.setUpdatedAt(LocalDateTime.now());

		Shipment updatedShipment = shipmentRepository.save(shipment);

		auditLogService.logActivitySafely(AuditAction.SHIPMENT_UPDATED, AuditEntityType.SHIPMENT,
				updatedShipment.getId(), "Customer updated shipment details", Map.of("trackingNumber",
						updatedShipment.getTrackingNumber(), "customerId", updatedShipment.getCustomerId()));

		return shipmentMapper.toResponseDto(updatedShipment);
	}

	@Override
	public ShipmentResponseDto cancelShipment(String id) {

		Shipment shipment = shipmentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Shipment not found with id: " + id));

		String currentUserId = getCurrentUserId();

		if (!shipment.getCustomerId().equals(currentUserId)) {
			throw new UnauthorizedException("You are not authorized to cancel this shipment");
		}

		if (shipment.getStatus() != ShipmentStatus.CREATED && shipment.getStatus() != ShipmentStatus.CONFIRMED) {

			throw new BadRequestException("Shipment cannot be cancelled after pickup");
		}

		ShipmentStatus previousStatus = shipment.getStatus();
		shipment.setStatus(ShipmentStatus.CANCELLED);

		addTrackingEvent(shipment, ShipmentStatus.CANCELLED, shipment.getSenderAddress().getCity(),
				"Shipment cancelled", currentUserId, null);

		shipment.setUpdatedAt(LocalDateTime.now());

		Shipment cancelledShipment = shipmentRepository.save(shipment);

		auditLogService.logActivitySafely(AuditAction.SHIPMENT_CANCELLED, AuditEntityType.SHIPMENT,
				cancelledShipment.getId(), "Customer cancelled shipment",
				Map.of("previousStatus", previousStatus.name(), "newStatus", ShipmentStatus.CANCELLED.name(),
						"customerId", cancelledShipment.getCustomerId()));

		return shipmentMapper.toResponseDto(cancelledShipment);
	}

	private void addTrackingEvent(Shipment shipment, ShipmentStatus status, String location, String description,
			String performedBy, String notes) {

		TrackingHistory trackingHistory = new TrackingHistory();

		trackingHistory.setStatus(status);
		trackingHistory.setTimestamp(LocalDateTime.now());
		trackingHistory.setLocation(location);
		trackingHistory.setDescription(description);
		trackingHistory.setPerformedBy(performedBy);
		trackingHistory.setNotes(notes);

		if (shipment.getTrackingHistory() == null) {
			shipment.setTrackingHistory(new java.util.ArrayList<>());
		}

		shipment.getTrackingHistory().add(trackingHistory);
	}

	private String generateTrackingNumber() {

		return "TRK-" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
	}

	private String getCurrentUserId() {

		String username = SecurityContextHolder.getContext().getAuthentication().getName();

		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));

		return user.getId();
	}

	@Override
	public PriceEstimateResponseDto estimatePrice(PriceEstimateRequestDto request) {

		BigDecimal estimatedPrice = pricingService.calculatePrice(request.getWeight(), request.getDistanceKm(),
				request.getPriority(), request.isCod());

		return new PriceEstimateResponseDto(estimatedPrice);
	}

	@Override
	public ShipmentTrackingResponseDto getTrackingHistory(String trackingNumber) {

		Shipment shipment = shipmentRepository.findByTrackingNumberIgnoreCase(trackingNumber)
				.orElseThrow(() -> new ResourceNotFoundException("Shipment not found"));

		List<TrackingHistoryDto> trackingHistory = shipmentMapper
				.toTrackingHistoryDtoList(shipment.getTrackingHistory());

		return new ShipmentTrackingResponseDto(shipment.getTrackingNumber(), shipment.getStatus(), trackingHistory);
	}

	@Override
	public ShipmentResponseDto updateShipmentStatus(String shipmentId, ShipmentStatus newStatus) {

		Shipment shipment = shipmentRepository.findById(shipmentId)
				.orElseThrow(() -> new ResourceNotFoundException("Shipment not found with id: " + shipmentId));

		ShipmentStatus currentStatus = shipment.getStatus();

		boolean validTransition = shipmentStatusService.isValidTransition(currentStatus, newStatus);

		if (!validTransition) {
			throw new BadRequestException(
					"Invalid shipment status transition from " + currentStatus + " to " + newStatus);
		}

		shipment.setStatus(newStatus);

		String currentUserId = getCurrentUserId();

		addTrackingEvent(shipment, newStatus, shipment.getSenderAddress().getCity(),
				"Shipment status changed from " + currentStatus + " to " + newStatus, currentUserId, null);

		shipment.setUpdatedAt(LocalDateTime.now());

		Shipment updatedShipment = shipmentRepository.save(shipment);

		auditLogService.logActivitySafely(AuditAction.SHIPMENT_STATUS_CHANGED, AuditEntityType.SHIPMENT,
				updatedShipment.getId(), "Shipment status changed from " + currentStatus + " to " + newStatus,
				Map.of("previousStatus", currentStatus.name(), "newStatus", newStatus.name()));

		if (newStatus == ShipmentStatus.CONFIRMED) {
			invoiceService.generateInvoice(updatedShipment);
		}

		shipmentNotificationService.shipmentStatusUpdated(updatedShipment.getCustomerId(), updatedShipment.getId(),
				updatedShipment.getTrackingNumber(), updatedShipment.getStatus().name());

		return shipmentMapper.toResponseDto(updatedShipment);
	}

}