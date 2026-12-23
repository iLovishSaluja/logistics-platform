
package com.lovish.logistic.platform.service;

import java.time.LocalDate;

import com.lovish.logistic.platform.dto.DateWiseTrendsDto;

public interface DateWiseTrendsService {

	DateWiseTrendsDto getDateWiseTrends(LocalDate startDate, LocalDate endDate);
}