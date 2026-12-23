package com.lovish.logistic.platform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lovish.logistic.platform.entity.Invoice;
import com.lovish.logistic.platform.service.InvoiceRetrievalService;

@RestController
@RequestMapping("/api/invoices")
@PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
public class InvoiceController {

	private final InvoiceRetrievalService invoiceRetrievalService;

	public InvoiceController(InvoiceRetrievalService invoiceRetrievalService) {
		this.invoiceRetrievalService = invoiceRetrievalService;
	}

	@GetMapping("/{invoiceId}")
	public ResponseEntity<Invoice> getInvoiceById(@PathVariable String invoiceId, Authentication authentication) {

		Invoice invoice = invoiceRetrievalService.getInvoiceById(invoiceId, authentication.getName());

		return ResponseEntity.ok(invoice);
	}

	@GetMapping("/shipment/{shipmentId}")
	public ResponseEntity<Invoice> getInvoiceByShipmentId(@PathVariable String shipmentId,
			Authentication authentication) {

		Invoice invoice = invoiceRetrievalService.getInvoiceByShipmentId(shipmentId, authentication.getName());

		return ResponseEntity.ok(invoice);
	}

	@GetMapping("/number/{invoiceNumber}")
	public ResponseEntity<Invoice> getInvoiceByNumber(@PathVariable String invoiceNumber,
			Authentication authentication) {

		Invoice invoice = invoiceRetrievalService.getInvoiceByNumber(invoiceNumber, authentication.getName());

		return ResponseEntity.ok(invoice);
	}
}