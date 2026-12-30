package com.lovish.logistic.platform.service;

import com.lovish.logistic.platform.entity.Invoice;
import com.lovish.logistic.platform.entity.Shipment;

public interface InvoiceService {

    Invoice generateInvoice(Shipment shipment);
}