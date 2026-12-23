package com.lovish.logistic.platform.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lovish.logistic.platform.dto.AdminDashboardAnalyticsDto;
import com.lovish.logistic.platform.dto.CodSettlementReportDto;
import com.lovish.logistic.platform.dto.DailyTrendDto;
import com.lovish.logistic.platform.dto.DateWiseTrendsDto;
import com.lovish.logistic.platform.dto.RevenuePaymentAnalyticsDto;
import com.lovish.logistic.platform.dto.ShipmentAnalyticsDto;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.exception.BadRequestException;

/**
 * Builds CSV from the existing report services, so exports match the JSON APIs.
 */
@Service
public class ReportExportService {

	private final AdminDashboardAnalyticsService dashboardService;
	private final ShipmentAnalyticsService shipmentService;
	private final RevenuePaymentAnalyticsService paymentService;
	private final DateWiseTrendsService trendsService;
	private final CodSettlementReportService codService;

	public ReportExportService(AdminDashboardAnalyticsService dashboardService,
			ShipmentAnalyticsService shipmentService, RevenuePaymentAnalyticsService paymentService,
			DateWiseTrendsService trendsService, CodSettlementReportService codService) {
		this.dashboardService = dashboardService;
		this.shipmentService = shipmentService;
		this.paymentService = paymentService;
		this.trendsService = trendsService;
		this.codService = codService;
	}

	public String exportCsv(String report, LocalDate startDate, LocalDate endDate, String deliveryAgentId) {
		return switch (report) {
		case "dashboard" -> dashboard();
		case "shipments" -> shipments();
		case "payments" -> payments();
		case "date-wise-trends" -> trends(startDate, endDate);
		case "cod-settlements" -> codSettlements(startDate, endDate, deliveryAgentId);
		default -> throw new BadRequestException("Unknown report: " + report
				+ ". Use dashboard, shipments, payments, date-wise-trends or cod-settlements");
		};
	}

	private String dashboard() {
		AdminDashboardAnalyticsDto d = dashboardService.getDashboardAnalytics();

		return summary(row("Total shipments", d.getTotalShipments()),
				row("Delivered shipments", d.getDeliveredShipments()),
				row("Pending shipments", d.getPendingShipments()), row("Failed shipments", d.getFailedShipments()),
				row("Total customers", d.getTotalCustomers()),
				row("Total delivery agents", d.getTotalDeliveryAgents()));
	}

	private String shipments() {
		ShipmentAnalyticsDto d = shipmentService.getShipmentAnalytics();

		return summary(row("Total shipments", d.getTotalShipments()),
				row("Delivered shipments", d.getDeliveredShipments()), row("Active shipments", d.getActiveShipments()),
				row("Failed shipments", d.getFailedShipments()), row("Cancelled shipments", d.getCancelledShipments()),
				row("Returned shipments", d.getReturnedShipments()),
				row("Delivery success rate", d.getDeliverySuccessRate()), row("Failure rate", d.getFailureRate()),
				row("Cancellation rate", d.getCancellationRate())) + "\r\n"
				+ distribution("Status", d.getShipmentStatusDistribution());
	}

	private String payments() {
		RevenuePaymentAnalyticsDto d = paymentService.getRevenuePaymentAnalytics();

		return summary(row("Total online payment transactions", d.getTotalOnlinePaymentTransactions()),
				row("Paid online payments", d.getPaidOnlinePayments()),
				row("Pending online payments", d.getPendingOnlinePayments()),
				row("Failed online payments", d.getFailedOnlinePayments()),
				row("Refunded online payments", d.getRefundedOnlinePayments()),
				row("Pending refund transactions", d.getPendingRefundTransactions()),
				row("Gross online revenue", d.getGrossOnlineRevenue()),
				row("Total refunded amount", d.getTotalRefundedAmount()),
				row("Net online revenue", d.getNetOnlineRevenue()),
				row("Total online shipments", d.getTotalOnlineShipments()),
				row("Total COD shipments", d.getTotalCodShipments()),
				row("Collected COD shipments", d.getCollectedCodShipments()),
				row("Pending COD collections", d.getPendingCodCollections()),
				row("Total COD funds collected", d.getTotalCodFundsCollected())) + "\r\n"
				+ distribution("Payment method", d.getPaymentMethodDistribution());
	}

	private String trends(LocalDate startDate, LocalDate endDate) {
		// Date validation already happens inside the trends service
		DateWiseTrendsDto d = trendsService.getDateWiseTrends(startDate, endDate);

		String summary = summary(row("Start date", d.startDate()), row("End date", d.endDate()),
				row("Shipments created", d.totalShipmentsCreated()),
				row("Successful online payments", d.totalSuccessfulOnlinePayments()),
				row("Gross online revenue", d.totalGrossOnlineRevenue()),
				row("Refunded amount", d.totalRefundedAmount()), row("Net online revenue", d.totalNetOnlineRevenue()),
				row("COD collections", d.totalCodCollections()),
				row("COD collected amount", d.totalCodCollectedAmount()));

		List<String> headers = new ArrayList<>(
				List.of("Date", "Shipments created", "Successful online payments", "Gross online revenue",
						"Refunded amount", "Net online revenue", "COD collections", "COD collected amount"));
		for (ShipmentStatus status : ShipmentStatus.values()) {
			headers.add(status.name());
		}

		List<List<Object>> rows = new ArrayList<>();
		for (DailyTrendDto day : d.dailyTrends()) {
			List<Object> row = new ArrayList<>(row(day.date(), day.shipmentsCreated(), day.successfulOnlinePayments(),
					day.grossOnlineRevenue(), day.refundedAmount(), day.netOnlineRevenue(), day.codCollections(),
					day.codCollectedAmount()));
			for (ShipmentStatus status : ShipmentStatus.values()) {
				row.add(day.currentShipmentStatusDistribution().getOrDefault(status.name(), 0L));
			}
			rows.add(row);
		}

		return summary + "\r\n" + table(headers, rows);
	}

	private String codSettlements(LocalDate fromDate, LocalDate toDate, String deliveryAgentId) {
		CodSettlementReportDto d = codService.getReport(fromDate, toDate, deliveryAgentId);

		String summary = summary(row("Total COD shipments", d.getTotalCodShipments()),
				row("Collected shipments", d.getTotalCollectedShipments()),
				row("Settled shipments", d.getTotalSettledShipments()),
				row("Pending settlement shipments", d.getPendingSettlementShipments()),
				row("Total COD collected", d.getTotalCodCollected()), row("Total COD settled", d.getTotalCodSettled()),
				row("Pending settlement amount", d.getPendingSettlementAmount()));

		List<List<Object>> rows = d.getShipments().stream()
				.map(s -> row(s.getShipmentId(), s.getTrackingNumber(), s.getDeliveryAgentId(),
						s.getExpectedCodAmount(), s.getCollectedAmount(), s.getCodCollectionStatus(),
						s.getCodSettlementStatus(), s.getCollectedAt(), s.getSettledAt()))
				.toList();

		return summary + "\r\n"
				+ table(List.of("Shipment ID", "Tracking number", "Delivery agent ID", "Expected COD amount",
						"Collected amount", "Collection status", "Settlement status", "Collected at", "Settled at"),
						rows);
	}

	@SafeVarargs
	private String summary(List<Object>... rows) {
		return table(List.of("Metric", "Value"), Arrays.asList(rows));
	}

	private String distribution(String label, Map<String, Long> counts) {
		return table(List.of(label, "Count"),
				counts.entrySet().stream().map(e -> row(e.getKey(), e.getValue())).toList());
	}

	private String table(List<String> headers, List<List<Object>> rows) {
		StringBuilder csv = new StringBuilder(line(headers));
		rows.forEach(r -> csv.append(line(r)));
		return csv.toString();
	}

	private String line(List<?> values) {
		return values.stream().map(this::value).collect(Collectors.joining(",")) + "\r\n";
	}

	private String value(Object value) {
		if (value == null) {
			return "";
		}
		String text = value.toString();

		// Stop spreadsheet apps from running text as a formula
		if (!(value instanceof Number) && !text.isEmpty() && "=+-@\t\r".indexOf(text.charAt(0)) >= 0) {
			text = "'" + text;
		}
		if (text.contains(",") || text.contains("\"") || text.contains("\n") || text.contains("\r")) {
			return "\"" + text.replace("\"", "\"\"") + "\"";
		}
		return text;
	}

	// Arrays.asList allows null values (List.of does not)
	private List<Object> row(Object... values) {
		return Arrays.asList(values);
	}
}