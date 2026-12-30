package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.lovish.logistic.platform.dto.AdminDashboardAnalyticsDto;
import com.lovish.logistic.platform.exception.BadRequestException;

@ExtendWith(MockitoExtension.class)
class ReportExportServiceTest {

	@Mock
	private AdminDashboardAnalyticsService dashboardService;
	@Mock
	private ShipmentAnalyticsService shipmentService;
	@Mock
	private RevenuePaymentAnalyticsService paymentService;
	@Mock
	private DateWiseTrendsService trendsService;
	@Mock
	private CodSettlementReportService codService;

	@InjectMocks
	private ReportExportService exportService;

	@Test
	void exportsDashboardAsCsv() {
		when(dashboardService.getDashboardAnalytics())
				.thenReturn(new AdminDashboardAnalyticsDto(150, 90, 45, 10, 120, 15));

		String csv = exportService.exportCsv("dashboard", null, null, null);

		assertTrue(csv.startsWith("Metric,Value"));
		assertTrue(csv.contains("Total shipments,150"));
		assertTrue(csv.contains("Total delivery agents,15"));
	}

	@Test
	void rejectsUnknownReport() {
		assertThrows(BadRequestException.class, () -> exportService.exportCsv("abc", null, null, null));
	}
}