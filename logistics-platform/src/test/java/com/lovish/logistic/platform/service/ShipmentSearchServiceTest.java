package com.lovish.logistic.platform.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;

import com.lovish.logistic.platform.dto.PageResponse;
import com.lovish.logistic.platform.dto.ShipmentFilter;
import com.lovish.logistic.platform.dto.ShipmentSummaryDto;
import com.lovish.logistic.platform.entity.Shipment;
import com.lovish.logistic.platform.entity.User;
import com.lovish.logistic.platform.enums.ShipmentStatus;
import com.lovish.logistic.platform.exception.BadRequestException;
import com.lovish.logistic.platform.mapper.ShipmentMapper;
import com.lovish.logistic.platform.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class ShipmentSearchServiceTest {

	@Mock
	private MongoTemplate mongoTemplate;
	@Mock
	private ShipmentMapper shipmentMapper;
	@Mock
	private UserRepository userRepository;
	@Mock
	private User user;

	@InjectMocks
	private ShipmentSearchService service;

	@Test
	void searchesOnlyTheLoggedInCustomersShipments() {
		when(user.getId()).thenReturn("c1");
		when(userRepository.findByUsername("lovish")).thenReturn(Optional.of(user));
		when(mongoTemplate.count(any(Query.class), eq(Shipment.class))).thenReturn(25L);
		when(mongoTemplate.find(any(Query.class), eq(Shipment.class))).thenReturn(List.of());

		PageResponse<ShipmentSummaryDto> result = service.searchMine("lovish", ShipmentStatus.DELIVERED, 2, 10);

		ArgumentCaptor<Query> captor = ArgumentCaptor.forClass(Query.class);
		verify(mongoTemplate).find(captor.capture(), eq(Shipment.class));

		assertEquals(3, result.totalPages());
		assertEquals(20, captor.getValue().getSkip());
		assertEquals(10, captor.getValue().getLimit());
		assertTrue(captor.getValue().toString().contains("c1"));
		assertTrue(captor.getValue().toString().contains("DELIVERED"));
	}

	@Test
	void rejectsInvalidPageSize() {
		ShipmentFilter filter = new ShipmentFilter(null, null, null, null, null, null, null, null);

		assertThrows(BadRequestException.class, () -> service.search(filter, 0, 101));
		assertThrows(BadRequestException.class, () -> service.search(filter, -1, 10));
	}
}