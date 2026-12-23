package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.lovish.logistic.platform.entity.Address;
import com.lovish.logistic.platform.entity.Invoice;
import com.lovish.logistic.platform.entity.PackageDetails;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.enums.Priority;
import com.lovish.logistic.platform.enums.ShipmentType;

class InvoiceSnapshotServiceTest {

	private InvoiceSnapshotService snapshotService;

	@BeforeEach
	void setUp() {
		snapshotService = new InvoiceSnapshotService();
	}

	@Test
	void shouldKeepAddressSnapshotWhenShipmentAddressChanges() {

		Shipment shipment = new Shipment();
		Invoice invoice = new Invoice();

		Address sender = new Address("Rahul", "9876543210", "House 10", "Panipat", "Haryana", "132103", "India");

		Address receiver = new Address("Aman", "9876501234", "Street 5", "Delhi", "Delhi", "110001", "India");

		shipment.setSenderAddress(sender);
		shipment.setReceiverAddress(receiver);

		snapshotService.copyShipmentDetails(shipment, invoice);

		// Change the original shipment after invoice creation.
		receiver.setCity("Mumbai");
		sender.setFullName("Changed Sender");

		// Invoice must retain the original details.
		assertEquals("Delhi", invoice.getReceiverAddress().getCity());
		assertEquals("Aman", invoice.getReceiverAddress().getFullName());
		assertEquals("Rahul", invoice.getSenderAddress().getFullName());

		// Shipment should contain the changed details.
		assertEquals("Mumbai", shipment.getReceiverAddress().getCity());
		assertEquals("Changed Sender", shipment.getSenderAddress().getFullName());

		// The invoice and shipment must have separate objects.
		assertNotSame(shipment.getSenderAddress(), invoice.getSenderAddress());
		assertNotSame(shipment.getReceiverAddress(), invoice.getReceiverAddress());
	}

	@Test
	void shouldKeepPackageSnapshotWhenShipmentPackageChanges() {

		Shipment shipment = new Shipment();
		Invoice invoice = new Invoice();

		PackageDetails packageDetails = new PackageDetails(2.5, 10.0, 8.0, 5.0, "Books");

		shipment.setPackageDetails(packageDetails);

		snapshotService.copyShipmentDetails(shipment, invoice);

		// Change the original shipment package.
		packageDetails.setWeight(5.0);
		packageDetails.setDescription("Electronics");

		// Invoice must retain original package details.
		assertEquals(2.5, invoice.getPackageDetails().getWeight());
		assertEquals("Books", invoice.getPackageDetails().getDescription());

		// Shipment must show the updated package details.
		assertEquals(5.0, shipment.getPackageDetails().getWeight());
		assertEquals("Electronics", shipment.getPackageDetails().getDescription());

		assertNotSame(shipment.getPackageDetails(), invoice.getPackageDetails());
	}

	@Test
	void shouldCopyPriorityAndShipmentType() {

		Shipment shipment = new Shipment();
		Invoice invoice = new Invoice();

		shipment.setPriority(Priority.STANDARD);
		shipment.setShipmentType(ShipmentType.P2P);

		snapshotService.copyShipmentDetails(shipment, invoice);

		assertEquals(Priority.STANDARD, invoice.getPriority());
		assertEquals(ShipmentType.P2P, invoice.getShipmentType());
	}

	@Test
	void shouldHandleNullAddressAndPackageDetails() {

		Shipment shipment = new Shipment();
		Invoice invoice = new Invoice();

		snapshotService.copyShipmentDetails(shipment, invoice);

		assertNull(invoice.getSenderAddress());
		assertNull(invoice.getReceiverAddress());
		assertNull(invoice.getPackageDetails());
	}
}