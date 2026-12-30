package com.lovish.logistic.platform.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.lovish.logistic.platform.entity.Invoice;

@Repository
public interface InvoiceRepository extends MongoRepository<Invoice, String> {

	Optional<Invoice> findByShipmentId(String shipmentId);

	boolean existsByShipmentId(String shipmentId);

	Optional<Invoice> findByInvoiceNumber(String invoiceNumber);

	Optional<Invoice> findByTrackingNumber(String trackingNumber);
}