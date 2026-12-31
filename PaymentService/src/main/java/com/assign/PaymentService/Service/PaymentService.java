package com.assign.PaymentService.Service;

import java.util.List;

import com.assign.PaymentService.Entity.Payment;
import com.assign.PaymentService.Entity.Payment.PaymentStatus;

public interface PaymentService {

    Payment createPayment(Payment payment);

    Payment getPaymentById(Long paymentId);

    List<Payment> getAllPayments();

    List<Payment> getPaymentsByBookingId(Long bookingId);

    List<Payment> getPaymentsByUserId(Long userId);

    Payment updatePaymentStatus(Long paymentId, PaymentStatus status);

    Payment getPaymentByTransactionId(String transactionId);

    Payment processPayment(Long paymentId);

    Payment refundPayment(Long paymentId);
}
