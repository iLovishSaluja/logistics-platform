package com.lovish.logistic.platform.service;

import org.springframework.stereotype.Service;

import com.lovish.logistic.platform.entity.Address;
import com.lovish.logistic.platform.entity.Invoice;
import com.lovish.logistic.platform.entity.PackageDetails;
import com.lovish.logistic.platform.entity.Shipment;

@Service
public class InvoiceSnapshotService {

	public void copyShipmentDetails(Shipment shipment, Invoice invoice) {

		if (shipment == null) {
			throw new IllegalArgumentException("Shipment cannot be null");
		}

		if (invoice == null) {
			throw new IllegalArgumentException("Invoice cannot be null");
		}

		invoice.setSenderAddress(copyAddress(shipment.getSenderAddress()));

		invoice.setReceiverAddress(copyAddress(shipment.getReceiverAddress()));

		invoice.setPackageDetails(copyPackageDetails(shipment.getPackageDetails()));

		invoice.setPriority(shipment.getPriority());

		invoice.setShipmentType(shipment.getShipmentType());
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
}