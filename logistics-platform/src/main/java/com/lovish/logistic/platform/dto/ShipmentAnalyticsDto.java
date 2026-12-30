
package com.lovish.logistic.platform.dto;

import java.math.BigDecimal;
import java.util.Map;

public class ShipmentAnalyticsDto {

	private long totalShipments;

	private Map<String, Long> shipmentStatusDistribution;

	private long deliveredShipments;
	private long activeShipments;
	private long failedShipments;
	private long cancelledShipments;
	private long returnedShipments;

	private BigDecimal deliverySuccessRate;
	private BigDecimal failureRate;
	private BigDecimal cancellationRate;

	public ShipmentAnalyticsDto() {
		super();
	}

	public ShipmentAnalyticsDto(long totalShipments, Map<String, Long> shipmentStatusDistribution,
			long deliveredShipments, long activeShipments, long failedShipments, long cancelledShipments,
			long returnedShipments, BigDecimal deliverySuccessRate, BigDecimal failureRate,
			BigDecimal cancellationRate) {

		this.totalShipments = totalShipments;
		this.shipmentStatusDistribution = shipmentStatusDistribution;
		this.deliveredShipments = deliveredShipments;
		this.activeShipments = activeShipments;
		this.failedShipments = failedShipments;
		this.cancelledShipments = cancelledShipments;
		this.returnedShipments = returnedShipments;
		this.deliverySuccessRate = deliverySuccessRate;
		this.failureRate = failureRate;
		this.cancellationRate = cancellationRate;
	}

	public long getTotalShipments() {
		return totalShipments;
	}

	public void setTotalShipments(long totalShipments) {
		this.totalShipments = totalShipments;
	}

	public Map<String, Long> getShipmentStatusDistribution() {
		return shipmentStatusDistribution;
	}

	public void setShipmentStatusDistribution(Map<String, Long> shipmentStatusDistribution) {
		this.shipmentStatusDistribution = shipmentStatusDistribution;
	}

	public long getDeliveredShipments() {
		return deliveredShipments;
	}

	public void setDeliveredShipments(long deliveredShipments) {
		this.deliveredShipments = deliveredShipments;
	}

	public long getActiveShipments() {
		return activeShipments;
	}

	public void setActiveShipments(long activeShipments) {
		this.activeShipments = activeShipments;
	}

	public long getFailedShipments() {
		return failedShipments;
	}

	public void setFailedShipments(long failedShipments) {
		this.failedShipments = failedShipments;
	}

	public long getCancelledShipments() {
		return cancelledShipments;
	}

	public void setCancelledShipments(long cancelledShipments) {
		this.cancelledShipments = cancelledShipments;
	}

	public long getReturnedShipments() {
		return returnedShipments;
	}

	public void setReturnedShipments(long returnedShipments) {
		this.returnedShipments = returnedShipments;
	}

	public BigDecimal getDeliverySuccessRate() {
		return deliverySuccessRate;
	}

	public void setDeliverySuccessRate(BigDecimal deliverySuccessRate) {
		this.deliverySuccessRate = deliverySuccessRate;
	}

	public BigDecimal getFailureRate() {
		return failureRate;
	}

	public void setFailureRate(BigDecimal failureRate) {
		this.failureRate = failureRate;
	}

	public BigDecimal getCancellationRate() {
		return cancellationRate;
	}

	public void setCancellationRate(BigDecimal cancellationRate) {
		this.cancellationRate = cancellationRate;
	}
}
