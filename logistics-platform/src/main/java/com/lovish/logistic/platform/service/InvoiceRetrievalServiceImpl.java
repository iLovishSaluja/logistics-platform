
package com.lovish.logistic.platform.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.lovish.logistic.platform.entity.Invoice;
import com.lovish.logistic.platform.entity.User;
import com.lovish.logistic.platform.enums.Role;
import com.lovish.logistic.platform.repository.InvoiceRepository;
import com.lovish.logistic.platform.repository.UserRepository;

@Service
public class InvoiceRetrievalServiceImpl implements InvoiceRetrievalService {

	private final InvoiceRepository invoiceRepository;
	private final UserRepository userRepository;

	public InvoiceRetrievalServiceImpl(InvoiceRepository invoiceRepository, UserRepository userRepository) {

		this.invoiceRepository = invoiceRepository;
		this.userRepository = userRepository;
	}

	@Override
	public Invoice getInvoiceById(String invoiceId, String username) {

		Invoice invoice = invoiceRepository.findById(invoiceId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Invoice not found"));

		return verifyAccess(invoice, username);
	}

	@Override
	public Invoice getInvoiceByShipmentId(String shipmentId, String username) {

		Invoice invoice = invoiceRepository.findByShipmentId(shipmentId).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Invoice not found for this shipment"));

		return verifyAccess(invoice, username);
	}

	@Override
	public Invoice getInvoiceByNumber(String invoiceNumber, String username) {

		Invoice invoice = invoiceRepository.findByInvoiceNumber(invoiceNumber)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Invoice not found"));

		return verifyAccess(invoice, username);
	}

	private Invoice verifyAccess(Invoice invoice, String username) {

		User user = userRepository.findByUsername(username).orElseThrow(
				() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authenticated user not found"));

		// Admin can access every invoice.
		if (user.getRole() == Role.ADMIN) {
			return invoice;
		}

		// Only customers can access customer invoices.
		if (user.getRole() != Role.CUSTOMER) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You are not allowed to access invoices");
		}

		// Customers can access only their own invoices.
		if (user.getId() == null || invoice.getCustomerId() == null || !user.getId().equals(invoice.getCustomerId())) {

			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Invoice not found");
		}

		return invoice;
	}
}
