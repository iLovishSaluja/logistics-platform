package com.lovish.logistic.platform.service;

import com.lovish.logistic.platform.entity.Invoice;

public interface InvoiceRetrievalService {

	Invoice getInvoiceById(String invoiceId, String username);

	Invoice getInvoiceByShipmentId(String shipmentId, String username);

	Invoice getInvoiceByNumber(String invoiceNumber, String username);
}