package com.assign.PaymentService.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assign.PaymentService.Entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {

	Payment findByPaymentId(Long paymentId);

	List<Payment> findPaymentByBookingId(Long bookingId);

	List<Payment> findPaymentByUserId(Long userId);

	Payment findPaymentByTransactionId(String transactionId);

}
