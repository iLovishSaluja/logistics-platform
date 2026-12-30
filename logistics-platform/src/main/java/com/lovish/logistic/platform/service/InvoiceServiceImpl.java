package com.lovish.logistic.platform.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.lovish.logistic.platform.entity.Address;
import com.lovish.logistic.platform.entity.Invoice;
import com.lovish.logistic.platform.entity.OnlinePayment;
import com.lovish.logistic.platform.entity.PackageDetails;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.enums.PaymentStatus;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.exception.BadRequestException;
import com.lovish.logistic.platform.exception.ResourceNotFoundException;
import com.lovish.logistic.platform.repository.InvoiceRepository;
import com.lovish.logistic.platform.repository.OnlinePaymentRepository;

@Service
public class InvoiceServiceImpl implements InvoiceService {

	private final InvoiceRepository invoiceRepository;
	private final InvoiceNumberService invoiceNumberService;
	private final OnlinePaymentRepository onlinePaymentRepository;
	private final InvoiceSnapshotService invoiceSnapshotService;

	public InvoiceServiceImpl(InvoiceRepository invoiceRepository, InvoiceNumberService invoiceNumberService,
			OnlinePaymentRepository onlinePaymentRepository, InvoiceSnapshotService invoiceSnapshotService) {
		super();
		this.invoiceRepository = invoiceRepository;
		this.invoiceNumberService = invoiceNumberService;
		this.onlinePaymentRepository = onlinePaymentRepository;
		this.invoiceSnapshotService = invoiceSnapshotService;
	}

	@Override
	public Invoice generateInvoice(Shipment shipment) {

		if (shipment == null || shipment.getId() == null) {
			throw new BadRequestException("Valid shipment is required to generate invoice");
		}

		// An invoice can only be generated for a confirmed shipment.
		if (shipment.getStatus() != ShipmentStatus.CONFIRMED) {
			throw new BadRequestException("Invoice can only be generated for confirmed shipments");
		}

		// Return the existing invoice instead of creating a duplicate.
		var existingInvoice = invoiceRepository.findByShipmentId(shipment.getId());

		if (existingInvoice.isPresent()) {
			return existingInvoice.get();
		}

		if (shipment.getShippingCost() == null || shipment.getShippingCost().compareTo(BigDecimal.ZERO) < 0) {
			throw new BadRequestException("Valid shipment shipping cost is required");
		}

		if (shipment.getSenderAddress() == null || shipment.getReceiverAddress() == null) {
			throw new BadRequestException("Sender and receiver details are required");
		}

		LocalDateTime now = LocalDateTime.now();

		Invoice invoice = new Invoice();

		invoice.setInvoiceNumber(invoiceNumberService.generateInvoiceNumber());

		invoice.setShipmentId(shipment.getId());
		invoice.setTrackingNumber(shipment.getTrackingNumber());
		invoice.setCustomerId(shipment.getCustomerId());

		// Store independent snapshots of shipment details.
		invoiceSnapshotService.copyShipmentDetails(shipment, invoice);

		invoice.setPriority(shipment.getPriority());
		invoice.setShipmentType(shipment.getShipmentType());

		// COD is recorded separately; it is not added to the shipping bill.
		invoice.setShippingCost(shipment.getShippingCost());
		invoice.setCodAmount(shipment.getCodAmount() == null ? BigDecimal.ZERO : shipment.getCodAmount());

		invoice.setTotalAmount(shipment.getShippingCost());
		invoice.setCurrency("INR");

		invoice.setPaymentMethod(shipment.getPaymentMethod());
		invoice.setPaymentPayer(shipment.getPaymentPayer());
		invoice.setPaymentStatus(shipment.getPaymentStatus());

		// Attach the latest online payment details, if available.
		if (shipment.getPaymentMethod() != null && shipment.getPaymentMethod().name().equals("ONLINE")) {

			onlinePaymentRepository
					.findFirstByShipmentIdAndCustomerIdOrderByCreatedAtDesc(shipment.getId(), shipment.getCustomerId())
					.ifPresent(payment -> copyOnlinePaymentDetails(invoice, payment));
		}

		invoice.setInvoiceDate(now);
		invoice.setCreatedAt(now);
		invoice.setUpdatedAt(now);

		try {
			return invoiceRepository.save(invoice);
		} catch (DuplicateKeyException exception) {

			// Handles a concurrent request that created the invoice first.
			return invoiceRepository.findByShipmentId(shipment.getId()).orElseThrow(() -> exception);
		}
	}

	private Address copyAddress(Address source) {

		if (source == null) {
			return null;
		}

		return new Address(source.getFullName(), source.getPhoneNumber(), source.getAddressLine(), source.getCity(),
				source.getState(), source.getPostalCode(), source.getCountry());
	}

	private PackageDetails copyPackageDetails(PackageDetails source) {

		if (source == null) {
			return null;
		}

		return new PackageDetails(source.getWeight(), source.getLength(), source.getWidth(), source.getHeight(),
				source.getDescription());
	}

	private void copyOnlinePaymentDetails(Invoice invoice, OnlinePayment payment) {

		invoice.setOnlinePaymentId(payment.getId());
		invoice.setTransactionReference(payment.getRazorpayPaymentId());

		// Use the latest payment record's status in the invoice snapshot.
		if (payment.getStatus() != null) {
			invoice.setPaymentStatus(payment.getStatus());
		}
	}
}