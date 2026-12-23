
package com.lovish.logistic.platform.dto;

import java.math.BigDecimal;
import java.util.Map;

public class RevenuePaymentAnalyticsDto {

	private long totalOnlinePaymentTransactions;

	private long paidOnlinePayments;
	private long pendingOnlinePayments;
	private long failedOnlinePayments;
	private long refundedOnlinePayments;
	private long pendingRefundTransactions;

	private BigDecimal grossOnlineRevenue;
	private BigDecimal totalRefundedAmount;
	private BigDecimal netOnlineRevenue;

	private long totalOnlineShipments;
	private long totalCodShipments;

	private long collectedCodShipments;
	private long pendingCodCollections;

	private BigDecimal totalCodFundsCollected;

	private Map<String, Long> paymentMethodDistribution;

	public RevenuePaymentAnalyticsDto() {
		super();
	}

	public RevenuePaymentAnalyticsDto(long totalOnlinePaymentTransactions, long paidOnlinePayments,
			long pendingOnlinePayments, long failedOnlinePayments, long refundedOnlinePayments,
			long pendingRefundTransactions, BigDecimal grossOnlineRevenue, BigDecimal totalRefundedAmount,
			BigDecimal netOnlineRevenue, long totalOnlineShipments, long totalCodShipments, long collectedCodShipments,
			long pendingCodCollections, BigDecimal totalCodFundsCollected,
			Map<String, Long> paymentMethodDistribution) {

		this.totalOnlinePaymentTransactions = totalOnlinePaymentTransactions;

		this.paidOnlinePayments = paidOnlinePayments;
		this.pendingOnlinePayments = pendingOnlinePayments;
		this.failedOnlinePayments = failedOnlinePayments;
		this.refundedOnlinePayments = refundedOnlinePayments;
		this.pendingRefundTransactions = pendingRefundTransactions;

		this.grossOnlineRevenue = grossOnlineRevenue;
		this.totalRefundedAmount = totalRefundedAmount;
		this.netOnlineRevenue = netOnlineRevenue;

		this.totalOnlineShipments = totalOnlineShipments;
		this.totalCodShipments = totalCodShipments;

		this.collectedCodShipments = collectedCodShipments;
		this.pendingCodCollections = pendingCodCollections;

		this.totalCodFundsCollected = totalCodFundsCollected;

		this.paymentMethodDistribution = paymentMethodDistribution;
	}

	public long getTotalOnlinePaymentTransactions() {
		return totalOnlinePaymentTransactions;
	}

	public void setTotalOnlinePaymentTransactions(long totalOnlinePaymentTransactions) {
		this.totalOnlinePaymentTransactions = totalOnlinePaymentTransactions;
	}

	public long getPaidOnlinePayments() {
		return paidOnlinePayments;
	}

	public void setPaidOnlinePayments(long paidOnlinePayments) {
		this.paidOnlinePayments = paidOnlinePayments;
	}

	public long getPendingOnlinePayments() {
		return pendingOnlinePayments;
	}

	public void setPendingOnlinePayments(long pendingOnlinePayments) {
		this.pendingOnlinePayments = pendingOnlinePayments;
	}

	public long getFailedOnlinePayments() {
		return failedOnlinePayments;
	}

	public void setFailedOnlinePayments(long failedOnlinePayments) {
		this.failedOnlinePayments = failedOnlinePayments;
	}

	public long getRefundedOnlinePayments() {
		return refundedOnlinePayments;
	}

	public void setRefundedOnlinePayments(long refundedOnlinePayments) {
		this.refundedOnlinePayments = refundedOnlinePayments;
	}

	public long getPendingRefundTransactions() {
		return pendingRefundTransactions;
	}

	public void setPendingRefundTransactions(long pendingRefundTransactions) {
		this.pendingRefundTransactions = pendingRefundTransactions;
	}

	public BigDecimal getGrossOnlineRevenue() {
		return grossOnlineRevenue;
	}

	public void setGrossOnlineRevenue(BigDecimal grossOnlineRevenue) {
		this.grossOnlineRevenue = grossOnlineRevenue;
	}

	public BigDecimal getTotalRefundedAmount() {
		return totalRefundedAmount;
	}

	public void setTotalRefundedAmount(BigDecimal totalRefundedAmount) {
		this.totalRefundedAmount = totalRefundedAmount;
	}

	public BigDecimal getNetOnlineRevenue() {
		return netOnlineRevenue;
	}

	public void setNetOnlineRevenue(BigDecimal netOnlineRevenue) {
		this.netOnlineRevenue = netOnlineRevenue;
	}

	public long getTotalOnlineShipments() {
		return totalOnlineShipments;
	}

	public void setTotalOnlineShipments(long totalOnlineShipments) {
		this.totalOnlineShipments = totalOnlineShipments;
	}

	public long getTotalCodShipments() {
		return totalCodShipments;
	}

	public void setTotalCodShipments(long totalCodShipments) {
		this.totalCodShipments = totalCodShipments;
	}

	public long getCollectedCodShipments() {
		return collectedCodShipments;
	}

	public void setCollectedCodShipments(long collectedCodShipments) {
		this.collectedCodShipments = collectedCodShipments;
	}

	public long getPendingCodCollections() {
		return pendingCodCollections;
	}

	public void setPendingCodCollections(long pendingCodCollections) {
		this.pendingCodCollections = pendingCodCollections;
	}

	public BigDecimal getTotalCodFundsCollected() {
		return totalCodFundsCollected;
	}

	public void setTotalCodFundsCollected(BigDecimal totalCodFundsCollected) {
		this.totalCodFundsCollected = totalCodFundsCollected;
	}

	public Map<String, Long> getPaymentMethodDistribution() {
		return paymentMethodDistribution;
	}

	public void setPaymentMethodDistribution(Map<String, Long> paymentMethodDistribution) {
		this.paymentMethodDistribution = paymentMethodDistribution;
	}
}
