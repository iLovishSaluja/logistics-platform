package com.lovish.logistic.platform.entity;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import com.lovish.logistic.platform.enums.PaymentMethod;
import com.lovish.logistic.platform.enums.PaymentStatus;

import java.lang.reflect.Field;

class InvoiceEntityTest {

    @Test
    void shouldHaveCorrectMongoCollection() {
        Document document = Invoice.class.getAnnotation(Document.class);

        assertNotNull(document);
        assertEquals("invoices", document.collection());
    }

    @Test
    void shouldHaveUniqueIndexesForInvoiceNumberAndShipmentId() throws Exception {
        Field invoiceNumber = Invoice.class.getDeclaredField("invoiceNumber");
        Field shipmentId = Invoice.class.getDeclaredField("shipmentId");

        assertTrue(invoiceNumber.getAnnotation(Indexed.class).unique());
        assertTrue(shipmentId.getAnnotation(Indexed.class).unique());
    }

    @Test
    void shouldSetAndRetrieveInvoiceFields() {
        Invoice invoice = new Invoice();

        invoice.setInvoiceNumber("INV-2026-000001");
        invoice.setShipmentId("shipment-123");
        invoice.setTrackingNumber("TRK-123456");
        invoice.setCustomerId("customer-123");
        invoice.setShippingCost(new BigDecimal("150.00"));
        invoice.setCodAmount(new BigDecimal("500.00"));
        invoice.setTotalAmount(new BigDecimal("650.00"));
        invoice.setPaymentMethod(PaymentMethod.COD);
        invoice.setPaymentStatus(PaymentStatus.PENDING);

        LocalDateTime now = LocalDateTime.now();
        invoice.setInvoiceDate(now);

        assertEquals("INV-2026-000001", invoice.getInvoiceNumber());
        assertEquals("shipment-123", invoice.getShipmentId());
        assertEquals("TRK-123456", invoice.getTrackingNumber());
        assertEquals("customer-123", invoice.getCustomerId());
        assertEquals(new BigDecimal("150.00"), invoice.getShippingCost());
        assertEquals(new BigDecimal("500.00"), invoice.getCodAmount());
        assertEquals(new BigDecimal("650.00"), invoice.getTotalAmount());
        assertEquals(PaymentMethod.COD, invoice.getPaymentMethod());
        assertEquals(PaymentStatus.PENDING, invoice.getPaymentStatus());
        assertEquals(now, invoice.getInvoiceDate());
        assertEquals("INR", invoice.getCurrency());
    }

    @Test
    void shouldSupportEmbeddedShipmentDetails() {
        Invoice invoice = new Invoice();

        Address sender = new Address();
        sender.setFullName("Sender");

        Address receiver = new Address();
        receiver.setFullName("Receiver");

        PackageDetails packageDetails = new PackageDetails();
        packageDetails.setWeight(2.5);

        invoice.setSenderAddress(sender);
        invoice.setReceiverAddress(receiver);
        invoice.setPackageDetails(packageDetails);

        assertEquals("Sender", invoice.getSenderAddress().getFullName());
        assertEquals("Receiver", invoice.getReceiverAddress().getFullName());
        assertEquals(2.5, invoice.getPackageDetails().getWeight());
    }
}