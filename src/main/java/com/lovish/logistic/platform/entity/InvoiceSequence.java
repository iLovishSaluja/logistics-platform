
package com.lovish.logistic.platform.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "invoice_sequences")
public class InvoiceSequence {

	@Id
	private String id;

	private long sequence;

	public InvoiceSequence() {
	}

	public InvoiceSequence(String id, long sequence) {
		this.id = id;
		this.sequence = sequence;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public long getSequence() {
		return sequence;
	}

	public void setSequence(long sequence) {
		this.sequence = sequence;
	}
}
