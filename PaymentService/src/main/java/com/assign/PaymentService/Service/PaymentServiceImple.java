package com.assign.PaymentService.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.assign.PaymentService.Entity.Payment;
import com.assign.PaymentService.Entity.Payment.PaymentStatus;
import com.assign.PaymentService.Repository.PaymentRepository;

@Service
public class PaymentServiceImple implements PaymentService {

	@Autowired
	private PaymentRepository paymentrepo;
	@Override
	public Payment createPayment(Payment payment) {
		// TODO Auto-generated method stub
		return paymentrepo.save(payment);
	}

	@Override
	public Payment getPaymentById(Long paymentId) {
		// TODO Auto-generated method stub
		return paymentrepo.findByPaymentId(paymentId);
	}

	@Override
	public List<Payment> getAllPayments() {
		// TODO Auto-generated method stub
		return paymentrepo.findAll();
	}

	@Override
	public List<Payment> getPaymentsByBookingId(Long bookingId) {
		// TODO Auto-generated method stub
		return paymentrepo.findPaymentByBookingId(bookingId);
	}

	@Override
	public List<Payment> getPaymentsByUserId(Long userId) {
		// TODO Auto-generated method stub
		return paymentrepo.findPaymentByUserId(userId);
	}

	@Override
	public Payment updatePaymentStatus(Long paymentId, PaymentStatus status) {

		Payment payment = paymentrepo.findByPaymentId(paymentId);
		payment.setPaymentStatus(status);
		paymentrepo.save(payment);
		return payment;
	}

	@Override
	public Payment getPaymentByTransactionId(String transactionId) {
		// TODO Auto-generated method stub
		return paymentrepo.findPaymentByTransactionId(transactionId);
	}

	@Override
	public Payment processPayment(Long paymentId) {
		Payment payment = paymentrepo.findByPaymentId(paymentId);
		if(payment == null)
		{
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment Not Found");
		}
		if(payment.getPaymentStatus() == PaymentStatus.PENDING)
		{
			payment.setPaymentStatus(PaymentStatus.SUCCESS);
		}
		paymentrepo.save(payment);
		return payment;
	}

	
	@Override
	public Payment refundPayment(Long paymentId) {
		Payment payment = paymentrepo.findByPaymentId(paymentId);
		if(payment == null)
		{
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment Not Found");
		}
		if(payment.getPaymentStatus() == PaymentStatus.SUCCESS)
		{
			payment.setPaymentStatus(PaymentStatus.REFUNDED);
		}
		paymentrepo.save(payment);
		return payment;
	}

}
