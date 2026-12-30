package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import com.lovish.logistic.platform.entity.Address;
import com.lovish.logistic.platform.entity.Invoice;
import com.lovish.logistic.platform.entity.OnlinePayment;
import com.lovish.logistic.platform.entity.PackageDetails;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.enums.PaymentMethod;
import com.lovish.logistic.platform.enums.PaymentPayer;
import com.lovish.logistic.platform.enums.PaymentStatus;
import com.lovish.logistic.platform.enums.Priority;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.enums.ShipmentType;
import com.lovish.logistic.platform.exception.BadRequestException;
import com.lovish.logistic.platform.repository.InvoiceRepository;
import com.lovish.logistic.platform.repository.OnlinePaymentRepository;

class InvoiceServiceImplTest {

	private InvoiceRepository invoiceRepository;
	private InvoiceNumberService invoiceNumberService;
	private OnlinePaymentRepository onlinePaymentRepository;
	private InvoiceServiceImpl invoiceService;
	private InvoiceSnapshotService invoiceSnapshotService;

	@BeforeEach
	void setUp() {

		invoiceRepository = mock(InvoiceRepository.class);

		invoiceNumberService = mock(InvoiceNumberService.class);

		onlinePaymentRepository = mock(OnlinePaymentRepository.class);

		invoiceSnapshotService = new InvoiceSnapshotService();

		invoiceService = new InvoiceServiceImpl(invoiceRepository, invoiceNumberService, onlinePaymentRepository,
				invoiceSnapshotService);
	}

	private Shipment createConfirmedShipment() {

		Shipment shipment = new Shipment();

		shipment.setId("SHIP-101");
		shipment.setTrackingNumber("TRK-101");
		shipment.setCustomerId("CUSTOMER-101");
		shipment.setStatus(ShipmentStatus.CONFIRMED);

		shipment.setSenderAddress(
				new Address("Lovish Saluja", "9876543210", "House 10", "Jhajjar", "Haryana", "124103", "India"));

		shipment.setReceiverAddress(
				new Address("Rahul Sharma", "9876501234", "Street 5", "Delhi", "Delhi", "110001", "India"));

		shipment.setPackageDetails(new PackageDetails(2.5, 10.0, 12.0, 15.0, "Books"));

		shipment.setPriority(Priority.STANDARD);
		shipment.setShipmentType(ShipmentType.P2P);

		shipment.setShippingCost(new BigDecimal("250.00"));
		shipment.setCodAmount(BigDecimal.ZERO);

		shipment.setPaymentMethod(PaymentMethod.ONLINE);
		shipment.setPaymentPayer(PaymentPayer.SENDER);
		shipment.setPaymentStatus(PaymentStatus.PAID);

		return shipment;
	}

	@Test
	void shouldGenerateAndSaveInvoiceSuccessfully() {

		Shipment shipment = createConfirmedShipment();

		when(invoiceRepository.findByShipmentId("SHIP-101")).thenReturn(Optional.empty());

		when(invoiceNumberService.generateInvoiceNumber()).thenReturn("INV-2026-000001");

		when(onlinePaymentRepository.findFirstByShipmentIdAndCustomerIdOrderByCreatedAtDesc("SHIP-101", "CUSTOMER-101"))
				.thenReturn(Optional.empty());

		when(invoiceRepository.save(any(Invoice.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Invoice result = invoiceService.generateInvoice(shipment);

		assertEquals("INV-2026-000001", result.getInvoiceNumber());
		assertEquals("SHIP-101", result.getShipmentId());
		assertEquals("TRK-101", result.getTrackingNumber());
		assertEquals("CUSTOMER-101", result.getCustomerId());

		assertEquals("Lovish Saluja", result.getSenderAddress().getFullName());

		assertEquals("Rahul Sharma", result.getReceiverAddress().getFullName());

		assertEquals(new BigDecimal("250.00"), result.getShippingCost());
		assertEquals(new BigDecimal("250.00"), result.getTotalAmount());

		verify(invoiceRepository).save(any(Invoice.class));
	}

	@Test
	void shouldReturnExistingInvoiceWithoutCreatingDuplicate() {

		Shipment shipment = createConfirmedShipment();

		Invoice existing = new Invoice();
		existing.setInvoiceNumber("INV-2026-000001");
		existing.setShipmentId("SHIP-101");

		when(invoiceRepository.findByShipmentId("SHIP-101")).thenReturn(Optional.of(existing));

		Invoice result = invoiceService.generateInvoice(shipment);

		assertSame(existing, result);

		verify(invoiceNumberService, never()).generateInvoiceNumber();
		verify(invoiceRepository, never()).save(any(Invoice.class));
	}

	@Test
	void shouldRejectInvoiceForUnconfirmedShipment() {

		Shipment shipment = createConfirmedShipment();
		shipment.setStatus(ShipmentStatus.CREATED);

		assertThrows(BadRequestException.class, () -> invoiceService.generateInvoice(shipment));

		verify(invoiceRepository, never()).save(any(Invoice.class));
	}

	@Test
	void shouldKeepCodSeparateFromShippingTotal() {

		Shipment shipment = createConfirmedShipment();

		shipment.setPaymentMethod(PaymentMethod.COD);
		shipment.setPaymentStatus(PaymentStatus.PENDING);
		shipment.setCodAmount(new BigDecimal("1000.00"));

		when(invoiceRepository.findByShipmentId("SHIP-101")).thenReturn(Optional.empty());

		when(invoiceNumberService.generateInvoiceNumber()).thenReturn("INV-2026-000002");

		when(invoiceRepository.save(any(Invoice.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Invoice result = invoiceService.generateInvoice(shipment);

		assertEquals(new BigDecimal("1000.00"), result.getCodAmount());
		assertEquals(new BigDecimal("250.00"), result.getTotalAmount());

		verify(onlinePaymentRepository, never()).findFirstByShipmentIdAndCustomerIdOrderByCreatedAtDesc(anyString(),
				anyString());
	}

	@Test
	void shouldSaveIndependentAddressSnapshot() {

		Shipment shipment = createConfirmedShipment();

		when(invoiceRepository.findByShipmentId("SHIP-101")).thenReturn(Optional.empty());

		when(invoiceNumberService.generateInvoiceNumber()).thenReturn("INV-2026-000003");

		when(onlinePaymentRepository.findFirstByShipmentIdAndCustomerIdOrderByCreatedAtDesc(anyString(), anyString()))
				.thenReturn(Optional.empty());

		ArgumentCaptor<Invoice> captor = ArgumentCaptor.forClass(Invoice.class);

		when(invoiceRepository.save(any(Invoice.class))).thenAnswer(invocation -> invocation.getArgument(0));

		invoiceService.generateInvoice(shipment);

		verify(invoiceRepository).save(captor.capture());

		Invoice savedInvoice = captor.getValue();

		shipment.getSenderAddress().setFullName("Changed Name");

		assertEquals("Lovish Saluja", savedInvoice.getSenderAddress().getFullName());
	}
}