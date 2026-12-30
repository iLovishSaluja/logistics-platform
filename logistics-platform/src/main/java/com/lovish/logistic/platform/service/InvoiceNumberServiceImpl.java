
package com.lovish.logistic.platform.service;

import java.time.LocalDate;
import java.util.Locale;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.lovish.logistic.platform.entity.InvoiceSequence;

@Service
public class InvoiceNumberServiceImpl implements InvoiceNumberService {

	private static final int MAX_RETRIES = 10;

	private final MongoTemplate mongoTemplate;

	public InvoiceNumberServiceImpl(MongoTemplate mongoTemplate) {
		this.mongoTemplate = mongoTemplate;
	}

	@Override
	public String generateInvoiceNumber() {

		int year = LocalDate.now().getYear();

		return generateInvoiceNumber(year);
	}

	/*
	 * Package-private overload: allows deterministic year-based testing without
	 * changing the production-facing service interface.
	 */
	String generateInvoiceNumber(int year) {

		String yearId = String.valueOf(year);

		Query query = Query.query(Criteria.where("_id").is(yearId));

		Update update = new Update().inc("sequence", 1);

		FindAndModifyOptions options = FindAndModifyOptions.options().upsert(true).returnNew(true);

		for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {

			try {

				InvoiceSequence sequence = mongoTemplate.findAndModify(query, update, options, InvoiceSequence.class);

				if (sequence == null) {
					throw new IllegalStateException("Unable to generate invoice sequence for year " + year);
				}

				return String.format(Locale.ROOT, "INV-%d-%06d", year, sequence.getSequence());

			} catch (DuplicateKeyException exception) {

				/*
				 * Concurrent first-time requests for a year can both attempt to create the same
				 * sequence document.
				 *
				 * One request inserts it. The other receives a duplicate key error and retries
				 * without upsert, incrementing the document created by the winning request.
				 */
				try {

					InvoiceSequence sequence = mongoTemplate.findAndModify(query, update,
							FindAndModifyOptions.options().upsert(false).returnNew(true), InvoiceSequence.class);

					if (sequence != null) {
						return String.format(Locale.ROOT, "INV-%d-%06d", year, sequence.getSequence());
					}

				} catch (DuplicateKeyException retryException) {
					// Retry the atomic operation.
				}
			}
		}

		throw new IllegalStateException(
				"Could not generate a unique invoice number after " + MAX_RETRIES + " attempts");
	}
}
