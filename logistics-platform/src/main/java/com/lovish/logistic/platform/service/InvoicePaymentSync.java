package com.lovish.logistic.platform.service;

import java.time.LocalDateTime;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.mapping.event.AbstractMongoEventListener;
import org.springframework.data.mongodb.core.mapping.event.AfterSaveEvent;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

import com.lovish.logistic.platform.entity.Invoice;
import com.lovish.logistic.platform.entity.OnlinePayment;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.enums.PaymentStatus;

/** Keeps invoice payment details in step with shipments and payments. */
@Component
public class InvoicePaymentSync extends AbstractMongoEventListener<Object> {

	private final MongoTemplate mongoTemplate;

	public InvoicePaymentSync(MongoTemplate mongoTemplate) {
		this.mongoTemplate = mongoTemplate;
	}

	@Override
	public void onAfterSave(AfterSaveEvent<Object> event) {
		Object saved = event.getSource();

		if (saved instanceof Shipment shipment && shipment.getPaymentStatus() != null) {
			update(shipment.getId(), new Update().set("paymentStatus", shipment.getPaymentStatus()));
		}

		if (saved instanceof OnlinePayment payment && payment.getStatus() == PaymentStatus.PAID) {
			update(payment.getShipmentId(), new Update()
					.set("onlinePaymentId", payment.getId())
					.set("transactionReference", payment.getRazorpayPaymentId()));
		}
	}

	private void update(String shipmentId, Update update) {
		mongoTemplate.updateFirst(Query.query(Criteria.where("shipmentId").is(shipmentId)),
				update.set("updatedAt", LocalDateTime.now()), Invoice.class);
	}
}