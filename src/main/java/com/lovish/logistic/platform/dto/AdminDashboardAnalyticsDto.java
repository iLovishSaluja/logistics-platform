
package com.lovish.logistic.platform.dto;

public class AdminDashboardAnalyticsDto {

	private long totalShipments;
	private long deliveredShipments;
	private long pendingShipments;
	private long failedShipments;
	private long totalCustomers;
	private long totalDeliveryAgents;

	public AdminDashboardAnalyticsDto() {
		super();
	}

	public AdminDashboardAnalyticsDto(long totalShipments, long deliveredShipments, long pendingShipments,
			long failedShipments, long totalCustomers, long totalDeliveryAgents) {

		this.totalShipments = totalShipments;
		this.deliveredShipments = deliveredShipments;
		this.pendingShipments = pendingShipments;
		this.failedShipments = failedShipments;
		this.totalCustomers = totalCustomers;
		this.totalDeliveryAgents = totalDeliveryAgents;
	}

	public long getTotalShipments() {
		return totalShipments;
	}

	public void setTotalShipments(long totalShipments) {
		this.totalShipments = totalShipments;
	}

	public long getDeliveredShipments() {
		return deliveredShipments;
	}

	public void setDeliveredShipments(long deliveredShipments) {
		this.deliveredShipments = deliveredShipments;
	}

	public long getPendingShipments() {
		return pendingShipments;
	}

	public void setPendingShipments(long pendingShipments) {
		this.pendingShipments = pendingShipments;
	}

	public long getFailedShipments() {
		return failedShipments;
	}

	public void setFailedShipments(long failedShipments) {
		this.failedShipments = failedShipments;
	}

	public long getTotalCustomers() {
		return totalCustomers;
	}

	public void setTotalCustomers(long totalCustomers) {
		this.totalCustomers = totalCustomers;
	}

	public long getTotalDeliveryAgents() {
		return totalDeliveryAgents;
	}

	public void setTotalDeliveryAgents(long totalDeliveryAgents) {
		this.totalDeliveryAgents = totalDeliveryAgents;
	}
}
