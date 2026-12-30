
package com.lovish.logistic.platform.entity;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "ratings")
public class Rating {

	@Id
	private String id;

	@Indexed(unique = true)
	private String shipmentId;

	private String customerId;

	private Integer stars;

	private String feedback;

	private Instant createdAt;

	public Rating() {
	}

	public Rating(String shipmentId, String customerId, Integer stars, String feedback) {
		this.shipmentId = shipmentId;
		this.customerId = customerId;
		this.stars = stars;
		this.feedback = feedback;
		this.createdAt = Instant.now();
	}

	public String getId() {
		return id;
	}

	public String getShipmentId() {
		return shipmentId;
	}

	public String getCustomerId() {
		return customerId;
	}

	public Integer getStars() {
		return stars;
	}

	public String getFeedback() {
		return feedback;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setShipmentId(String shipmentId) {
		this.shipmentId = shipmentId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public void setStars(Integer stars) {
		this.stars = stars;
	}

	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
}
