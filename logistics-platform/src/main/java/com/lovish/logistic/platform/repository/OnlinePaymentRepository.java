package com.lovish.logistic.platform.repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.lovish.logistic.platform.entity.OnlinePayment;
import com.lovish.logistic.platform.enums.PaymentStatus;
import com.lovish.logistic.platform.enums.RefundStatus;

public interface OnlinePaymentRepository extends MongoRepository<OnlinePayment, String> {

	Optional<OnlinePayment> findFirstByShipmentIdAndCustomerIdOrderByCreatedAtDesc(String shipmentId,
			String customerId);

	Optional<OnlinePayment> findByRazorpayOrderId(String razorpayOrderId);

	Optional<OnlinePayment> findByRazorpayPaymentId(String razorpayPaymentId);

	List<OnlinePayment> findByCustomerIdOrderByCreatedAtDesc(String customerId);

	long countByStatus(PaymentStatus status);

	long countByRefundStatus(RefundStatus refundStatus);

	List<OnlinePayment> findByStatusIn(Collection<PaymentStatus> statuses);

	// List<OnlinePayment>
	// findByCreatedAtGreaterThanEqualAndCreatedAtLessThanAndStatusIn(LocalDateTime
	// startDate,
	// LocalDateTime endDate, Collection<PaymentStatus> statuses);

	@Query("{ 'createdAt': { '$gte': ?0, '$lt': ?1 }, 'status': { '$in': ?2 } }")
	List<OnlinePayment> findByCreatedAtBetweenAndStatusIn(LocalDateTime start, LocalDateTime end,
			Collection<PaymentStatus> statuses);

}