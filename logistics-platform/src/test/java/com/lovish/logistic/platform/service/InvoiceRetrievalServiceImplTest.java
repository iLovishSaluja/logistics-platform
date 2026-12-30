package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import com.lovish.logistic.platform.entity.Invoice;
import com.lovish.logistic.platform.entity.User;
import com.lovish.logistic.platform.enums.Role;
import com.lovish.logistic.platform.repository.InvoiceRepository;
import com.lovish.logistic.platform.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class InvoiceRetrievalServiceImplTest {

    @Mock
    private InvoiceRepository invoiceRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private InvoiceRetrievalServiceImpl invoiceRetrievalService;

    private User customer;
    private Invoice invoice;

    @BeforeEach
    void setUp() {

        customer = new User();
        customer.setId("customer-101");
        customer.setUsername("customer1");
        customer.setRole(Role.CUSTOMER);

        invoice = new Invoice();
        invoice.setId("invoice-101");
        invoice.setInvoiceNumber("INV-2026-000001");
        invoice.setShipmentId("shipment-101");
        invoice.setCustomerId("customer-101");
    }

    @Test
    void shouldRetrieveInvoiceByIdForOwner() {

        when(invoiceRepository.findById("invoice-101"))
                .thenReturn(Optional.of(invoice));

        when(userRepository.findByUsername("customer1"))
                .thenReturn(Optional.of(customer));

        Invoice result = invoiceRetrievalService.getInvoiceById(
                "invoice-101", "customer1");

        assertEquals("invoice-101", result.getId());
        assertEquals("INV-2026-000001", result.getInvoiceNumber());
    }

    @Test
    void shouldRetrieveInvoiceByShipmentIdForOwner() {

        when(invoiceRepository.findByShipmentId("shipment-101"))
                .thenReturn(Optional.of(invoice));

        when(userRepository.findByUsername("customer1"))
                .thenReturn(Optional.of(customer));

        Invoice result = invoiceRetrievalService.getInvoiceByShipmentId(
                "shipment-101", "customer1");

        assertEquals("shipment-101", result.getShipmentId());
    }

    @Test
    void shouldRetrieveInvoiceByNumberForOwner() {

        when(invoiceRepository.findByInvoiceNumber("INV-2026-000001"))
                .thenReturn(Optional.of(invoice));

        when(userRepository.findByUsername("customer1"))
                .thenReturn(Optional.of(customer));

        Invoice result = invoiceRetrievalService.getInvoiceByNumber(
                "INV-2026-000001", "customer1");

        assertEquals("INV-2026-000001", result.getInvoiceNumber());
    }

    @Test
    void shouldAllowAdminToRetrieveAnyInvoice() {

        User admin = new User();
        admin.setId("admin-101");
        admin.setUsername("admin1");
        admin.setRole(Role.ADMIN);

        when(invoiceRepository.findById("invoice-101"))
                .thenReturn(Optional.of(invoice));

        when(userRepository.findByUsername("admin1"))
                .thenReturn(Optional.of(admin));

        Invoice result = invoiceRetrievalService.getInvoiceById(
                "invoice-101", "admin1");

        assertEquals("invoice-101", result.getId());
    }

    @Test
    void shouldRejectAnotherCustomersInvoice() {

        User anotherCustomer = new User();
        anotherCustomer.setId("customer-202");
        anotherCustomer.setUsername("customer2");
        anotherCustomer.setRole(Role.CUSTOMER);

        when(invoiceRepository.findById("invoice-101"))
                .thenReturn(Optional.of(invoice));

        when(userRepository.findByUsername("customer2"))
                .thenReturn(Optional.of(anotherCustomer));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> invoiceRetrievalService.getInvoiceById(
                        "invoice-101", "customer2"));

        assertEquals(404, exception.getStatusCode().value());
    }

    @Test
    void shouldRejectDeliveryAgent() {

        User agent = new User();
        agent.setId("agent-101");
        agent.setUsername("agent1");
        agent.setRole(Role.DELIVERY_AGENT);

        when(invoiceRepository.findById("invoice-101"))
                .thenReturn(Optional.of(invoice));

        when(userRepository.findByUsername("agent1"))
                .thenReturn(Optional.of(agent));

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> invoiceRetrievalService.getInvoiceById(
                        "invoice-101", "agent1"));

        assertEquals(403, exception.getStatusCode().value());
    }

    @Test
    void shouldReturnNotFoundWhenInvoiceDoesNotExist() {

        when(invoiceRepository.findById("missing-invoice"))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> invoiceRetrievalService.getInvoiceById(
                        "missing-invoice", "customer1"));

        assertEquals(404, exception.getStatusCode().value());
    }
}