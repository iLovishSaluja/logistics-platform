package com.lovish.logistic.platform.controller;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lovish.logistic.platform.service.ReportExportService;

@RestController
@RequestMapping("/api/admin/reports")
@PreAuthorize("hasRole('ADMIN')")
public class AdminReportExportController {

	private final ReportExportService exportService;

	public AdminReportExportController(ReportExportService exportService) {
		this.exportService = exportService;
	}

	@GetMapping("/{report}/export")
	public ResponseEntity<byte[]> export(@PathVariable("report") String report,
			@RequestParam(name = "startDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
			@RequestParam(name = "endDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
			@RequestParam(name = "deliveryAgentId", required = false) String deliveryAgentId) {

		// The leading BOM makes Excel read the file as UTF-8
		byte[] file = ("\uFEFF" + exportService.exportCsv(report, startDate, endDate, deliveryAgentId))
				.getBytes(StandardCharsets.UTF_8);

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION,
						"attachment; filename=\"" + report + "-report-" + LocalDate.now() + ".csv\"")
				.contentType(MediaType.parseMediaType("text/csv;charset=UTF-8")).body(file);
	}
}